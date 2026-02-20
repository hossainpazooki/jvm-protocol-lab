package com.hossain.protocol.message;

public record TransferComplete(
        int sessionId,
        boolean integrityVerified
) implements ProtocolMessage {

    public static final byte TYPE = 0x08;

    @Override
    public byte messageType() {
        return TYPE;
    }
}
