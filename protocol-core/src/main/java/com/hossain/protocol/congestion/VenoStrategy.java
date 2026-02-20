package com.hossain.protocol.congestion;

/**
 * TCP Veno congestion control: distinguishes random loss from congestion loss
 * using the estimated number of backlogged packets (N).
 * <p>
 * When N < beta, loss is likely random — halve window less aggressively (cwnd * 4/5).
 * When N >= beta, loss is congestion — standard Reno halving (cwnd / 2).
 * </p>
 */
public final class VenoStrategy implements CongestionStrategy {

    private static final double BETA = 3.0;

    private double baseRtt = Double.MAX_VALUE;

    @Override
    public CongestionState onAck(CongestionState current) {
        if (current.rttMs() > 0 && current.rttMs() < baseRtt) {
            baseRtt = current.rttMs();
        }

        double backlog = estimateBacklog(current);

        double newCwnd;
        if (current.cwnd() < current.ssthresh()) {
            newCwnd = current.cwnd() + 1.0;
        } else {
            // Veno modification: slower increase when backlog is high
            if (backlog < BETA) {
                newCwnd = current.cwnd() + 1.0 / current.cwnd();
            } else {
                newCwnd = current.cwnd() + 1.0 / (current.cwnd() * 2.0);
            }
        }
        return new CongestionState(newCwnd, current.ssthresh(), current.rttMs(),
                current.packetsSent() + 1, current.lossCount());
    }

    @Override
    public CongestionState onLoss(CongestionState current) {
        double backlog = estimateBacklog(current);
        double newCwnd;
        double newSsthresh;

        if (backlog < BETA) {
            // Random loss: less aggressive reduction
            newCwnd = current.cwnd() * 4.0 / 5.0;
            newSsthresh = newCwnd;
        } else {
            // Congestion loss: standard Reno halving
            newSsthresh = Math.max(current.cwnd() / 2.0, 2.0);
            newCwnd = newSsthresh;
        }
        return new CongestionState(Math.max(newCwnd, 2.0), Math.max(newSsthresh, 2.0),
                current.rttMs(), current.packetsSent(), current.lossCount() + 1);
    }

    @Override
    public CongestionState onTimeout(CongestionState current) {
        double newSsthresh = Math.max(current.cwnd() / 2.0, 2.0);
        return new CongestionState(1.0, newSsthresh, current.rttMs(),
                current.packetsSent(), current.lossCount() + 1);
    }

    @Override
    public String name() {
        return "veno";
    }

    private double estimateBacklog(CongestionState current) {
        if (baseRtt == Double.MAX_VALUE || current.rttMs() <= 0) {
            return 0.0;
        }
        double diff = current.rttMs() - baseRtt;
        return current.cwnd() * (diff / baseRtt);
    }
}
