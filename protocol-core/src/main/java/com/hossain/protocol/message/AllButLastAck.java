package com.hossain.protocol.message;

public record AllButLastAck(
        int sessionId,
        int lastMissingSequence
) implements ProtocolMessage {

    public static final byte TYPE = 0x07;

    @Override
    public byte messageType() {
        return TYPE;
    }
}
