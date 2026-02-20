package com.hossain.protocol.congestion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VenoStrategyTest {

    private final VenoStrategy veno = new VenoStrategy();

    @Test
    void shouldBeLessAggressiveOnRandomLoss() {
        // Low backlog (rtt close to base) → random loss → cwnd * 4/5
        var state = new CongestionState(20.0, 64.0, 50.0, 200, 0);
        // Prime baseRtt with a low value
        veno.onAck(new CongestionState(10.0, 64.0, 50.0, 0, 0));
        var after = veno.onLoss(state);
        // Should reduce less than Reno's halving
        assertTrue(after.cwnd() > 10.0, "Veno should be less aggressive than Reno halving");
    }

    @Test
    void shouldHalveOnCongestionLoss() {
        // High backlog (rtt much higher than base) → congestion loss → cwnd / 2
        var state = new CongestionState(20.0, 64.0, 200.0, 200, 0);
        // Prime baseRtt with low value, then measure with high rtt
        veno.onAck(new CongestionState(10.0, 64.0, 10.0, 0, 0));
        var after = veno.onLoss(state);
        assertEquals(10.0, after.cwnd(), 0.5);
    }
}
