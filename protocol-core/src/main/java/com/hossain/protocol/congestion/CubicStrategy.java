package com.hossain.protocol.congestion;

/**
 * CUBIC congestion control: uses a cubic function for window growth,
 * providing better bandwidth utilization on high-BDP networks.
 */
public final class CubicStrategy implements CongestionStrategy {

    private static final double C = 0.4;
    private static final double BETA_CUBIC = 0.7;

    private double wMax = 0;
    private long epochStart = 0;

    @Override
    public CongestionState onAck(CongestionState current) {
        if (epochStart == 0) {
            epochStart = System.nanoTime();
            wMax = current.cwnd();
        }

        double t = (System.nanoTime() - epochStart) / 1_000_000_000.0; // seconds
        double k = Math.cbrt(wMax * (1 - BETA_CUBIC) / C);
        double wCubic = C * Math.pow(t - k, 3) + wMax;

        double newCwnd;
        if (current.cwnd() < current.ssthresh()) {
            newCwnd = current.cwnd() + 1.0;
        } else {
            newCwnd = Math.max(wCubic, current.cwnd() + 1.0 / current.cwnd());
        }

        return new CongestionState(newCwnd, current.ssthresh(), current.rttMs(),
                current.packetsSent() + 1, current.lossCount());
    }

    @Override
    public CongestionState onLoss(CongestionState current) {
        wMax = current.cwnd();
        epochStart = 0;
        double newSsthresh = Math.max(current.cwnd() * BETA_CUBIC, 2.0);
        return new CongestionState(newSsthresh, newSsthresh, current.rttMs(),
                current.packetsSent(), current.lossCount() + 1);
    }

    @Override
    public CongestionState onTimeout(CongestionState current) {
        wMax = current.cwnd();
        epochStart = 0;
        double newSsthresh = Math.max(current.cwnd() * BETA_CUBIC, 2.0);
        return new CongestionState(1.0, newSsthresh, current.rttMs(),
                current.packetsSent(), current.lossCount() + 1);
    }

    @Override
    public String name() {
        return "cubic";
    }
}
