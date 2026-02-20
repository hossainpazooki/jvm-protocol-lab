package com.hossain.protocol.handler;

import com.hossain.protocol.message.DataMessage;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;

/**
 * Reassembles received data chunks into the original file, handling
 * out-of-order delivery and duplicate detection.
 */
public class FileAssemblyHandler extends SimpleChannelInboundHandler<DataMessage> {

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, DataMessage msg) throws Exception {
        // TODO: Buffer chunks, write to output when contiguous range available
        throw new UnsupportedOperationException("FileAssemblyHandler not yet implemented");
    }
}
