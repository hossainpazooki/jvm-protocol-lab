package com.hossain.protocol.congestion;

/**
 * TCP Reno congestion control: AIMD (Additive Increase, Multiplicative Decrease).
 * <ul>
 *   <li>Slow start: cwnd doubles each RTT until ssthresh</li>
 *   <li>Congestion avoidance: cwnd += 1/cwnd per ACK</li>
 *   <li>Loss: ssthresh = cwnd/2, cwnd = ssthresh</li>
 * </ul>
 */
public final class RenoStrategy implements CongestionStrategy {

    @Override
    public CongestionState onAck(CongestionState current) {
        double newCwnd;
        if (current.cwnd() < current.ssthresh()) {
            // Slow start: exponential growth
            newCwnd = current.cwnd() + 1.0;
        } else {
            // Congestion avoidance: linear growth
            newCwnd = current.cwnd() + 1.0 / current.cwnd();
        }
        return new CongestionState(newCwnd, current.ssthresh(), current.rttMs(),
                current.packetsSent() + 1, current.lossCount());
    }

    @Override
    public CongestionState onLoss(CongestionState current) {
        double newSsthresh = Math.max(current.cwnd() / 2.0, 2.0);
        return new CongestionState(newSsthresh, newSsthresh, current.rttMs(),
                current.packetsSent(), current.lossCount() + 1);
    }

    @Override
    public CongestionState onTimeout(CongestionState current) {
        double newSsthresh = Math.max(current.cwnd() / 2.0, 2.0);
        return new CongestionState(1.0, newSsthresh, current.rttMs(),
                current.packetsSent(), current.lossCount() + 1);
    }

    @Override
    public String name() {
        return "reno";
    }
}
