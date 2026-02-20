package com.hossain.protocol.message;

import java.util.BitSet;

public record AckBitmapResponse(
        int sessionId,
        int fromSequence,
        BitSet bitmap
) implements ProtocolMessage {

    public static final byte TYPE = 0x06;

    @Override
    public byte messageType() {
        return TYPE;
    }
}
