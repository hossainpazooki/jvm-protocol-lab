package com.hossain.protocol.congestion;

/**
 * Sealed interface for pluggable congestion control algorithms.
 * Implementations adjust the congestion window based on ACK/loss events.
 */
public sealed interface CongestionStrategy
        permits RenoStrategy, VenoStrategy, CubicStrategy {

    CongestionState onAck(CongestionState current);

    CongestionState onLoss(CongestionState current);

    CongestionState onTimeout(CongestionState current);

    String name();
}
