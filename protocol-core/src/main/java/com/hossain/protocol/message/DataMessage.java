package com.hossain.protocol.message;

public record DataMessage(
        int sessionId,
        int sequenceNumber,
        byte[] payload,
        byte[] chunkHash
) implements ProtocolMessage {

    public static final byte TYPE = 0x03;

    @Override
    public byte messageType() {
        return TYPE;
    }
}
