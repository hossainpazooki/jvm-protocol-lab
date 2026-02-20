package com.hossain.protocol.message;

public record AckBitmapRequest(
        int sessionId,
        int fromSequence,
        int toSequence
) implements ProtocolMessage {

    public static final byte TYPE = 0x05;

    @Override
    public byte messageType() {
        return TYPE;
    }
}
