package com.hossain.protocol.message;

public record InitMessage(
        int sessionId,
        long fileSize,
        int chunkSize,
        int totalChunks,
        byte[] fileHash
) implements ProtocolMessage {

    public static final byte TYPE = 0x01;

    @Override
    public byte messageType() {
        return TYPE;
    }
}
