package com.hossain.protocol.message;

public record InitAck(
        int sessionId,
        int receiverWindowSize
) implements ProtocolMessage {

    public static final byte TYPE = 0x02;

    @Override
    public byte messageType() {
        return TYPE;
    }
}
