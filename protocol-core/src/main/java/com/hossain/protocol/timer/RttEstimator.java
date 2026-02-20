package com.hossain.protocol.timer;

/**
 * Jacobson/Karels adaptive RTO estimation.
 * Maintains smoothed RTT (SRTT) and RTT variation (RTTVAR) to compute
 * a retransmission timeout that adapts to network conditions.
 */
public class RttEstimator {

    private static final double ALPHA = 0.125;   // SRTT smoothing factor
    private static final double BETA = 0.25;     // RTTVAR smoothing factor
    private static final long MIN_RTO_MS = 200;
    private static final long MAX_RTO_MS = 60_000;

    private double srtt = -1;
    private double rttvar = -1;
    private long rto = 1000; // initial RTO: 1 second

    public void update(long sampleRttMs) {
        if (srtt < 0) {
            // First measurement
            srtt = sampleRttMs;
            rttvar = sampleRttMs / 2.0;
        } else {
            rttvar = (1 - BETA) * rttvar + BETA * Math.abs(srtt - sampleRttMs);
            srtt = (1 - ALPHA) * srtt + ALPHA * sampleRttMs;
        }
        rto = Math.max(MIN_RTO_MS, Math.min(MAX_RTO_MS, (long) (srtt + 4 * rttvar)));
    }

    public long getRtoMs() {
        return rto;
    }

    public double getSmoothedRttMs() {
        return srtt;
    }

    public double getRttVariation() {
        return rttvar;
    }

    public void backoff() {
        rto = Math.min(MAX_RTO_MS, rto * 2);
    }
}
