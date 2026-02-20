package com.hossain.protocol.congestion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RenoStrategyTest {

    private final RenoStrategy reno = new RenoStrategy();

    @Test
    void shouldDoubleWindowDuringSlowStart() {
        var state = CongestionState.initial(); // cwnd=1, ssthresh=64
        state = reno.onAck(state); // cwnd should be 2
        assertEquals(2.0, state.cwnd(), 0.01);
    }

    @Test
    void shouldGrowLinearlyDuringCongestionAvoidance() {
        var state = new CongestionState(64.0, 64.0, 100.0, 100, 0);
        var after = reno.onAck(state);
        // cwnd should increase by ~1/64
        assertTrue(after.cwnd() > 64.0);
        assertTrue(after.cwnd() < 65.0);
    }

    @Test
    void shouldHalveWindowOnLoss() {
        var state = new CongestionState(20.0, 64.0, 100.0, 200, 0);
        var after = reno.onLoss(state);
        assertEquals(10.0, after.cwnd(), 0.01);
        assertEquals(10.0, after.ssthresh(), 0.01);
        assertEquals(1, after.lossCount());
    }

    @Test
    void shouldResetToOneOnTimeout() {
        var state = new CongestionState(20.0, 64.0, 100.0, 200, 0);
        var after = reno.onTimeout(state);
        assertEquals(1.0, after.cwnd(), 0.01);
        assertEquals(10.0, after.ssthresh(), 0.01);
    }
}
