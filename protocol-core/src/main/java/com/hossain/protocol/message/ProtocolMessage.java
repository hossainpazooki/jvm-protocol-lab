package com.hossain.protocol.message;

/**
 * Sealed interface representing all protocol message types.
 * Each packet type in the reliable UDP protocol is a permitted subtype.
 */
public sealed interface ProtocolMessage
        permits InitMessage, InitAck, DataMessage, FinalDataMessage,
                AckBitmapRequest, AckBitmapResponse, AllButLastAck,
                TransferComplete {

    byte messageType();

    int sessionId();
}
