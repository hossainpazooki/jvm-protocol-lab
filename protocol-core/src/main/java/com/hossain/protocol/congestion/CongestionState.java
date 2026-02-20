package com.hossain.protocol.congestion;

/**
 * Immutable snapshot of congestion control state.
 *
 * @param cwnd        current congestion window size (in packets)
 * @param ssthresh    slow-start threshold
 * @param rttMs       smoothed round-trip time in milliseconds
 * @param packetsSent cumulative packets sent
 * @param lossCount   cumulative loss events detected
 */
public record CongestionState(
        double cwnd,
        double ssthresh,
        double rttMs,
        long packetsSent,
        long lossCount
) {

    public static CongestionState initial() {
        return new CongestionState(1.0, 64.0, 0.0, 0, 0);
    }
}
