package com.hossain.protocol.handler;

import com.hossain.protocol.message.AckBitmapRequest;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;

import java.util.BitSet;

/**
 * Manages selective acknowledgment using bitmap-based tracking.
 * Responds to {@link AckBitmapRequest} with a bitmap of received sequences.
 */
public class SelectiveAckHandler extends SimpleChannelInboundHandler<AckBitmapRequest> {

    private final BitSet receivedBitmap = new BitSet();

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, AckBitmapRequest msg) throws Exception {
        // TODO: Build bitmap response from receivedBitmap for the requested range
        throw new UnsupportedOperationException("SelectiveAckHandler not yet implemented");
    }

    public void markReceived(int sequenceNumber) {
        receivedBitmap.set(sequenceNumber);
    }

    public boolean isReceived(int sequenceNumber) {
        return receivedBitmap.get(sequenceNumber);
    }
}
