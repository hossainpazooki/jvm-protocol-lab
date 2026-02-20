package com.hossain.protocol.handler;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SelectiveAckHandlerTest {

    @Test
    void shouldTrackReceivedSequences() {
        var handler = new SelectiveAckHandler();
        handler.markReceived(0);
        handler.markReceived(2);
        handler.markReceived(5);

        assertTrue(handler.isReceived(0));
        assertFalse(handler.isReceived(1));
        assertTrue(handler.isReceived(2));
        assertFalse(handler.isReceived(3));
        assertTrue(handler.isReceived(5));
    }
}
