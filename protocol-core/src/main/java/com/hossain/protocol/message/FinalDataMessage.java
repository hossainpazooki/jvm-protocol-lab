package com.hossain.protocol.message;

public record FinalDataMessage(
        int sessionId,
        int sequenceNumber,
        byte[] payload,
        byte[] chunkHash
) implements ProtocolMessage {

    public static final byte TYPE = 0x04;

    @Override
    public byte messageType() {
        return TYPE;
    }
}
