package com.hossain.protocol.handler;

import com.hossain.protocol.message.InitAck;
import com.hossain.protocol.message.InitMessage;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;

/**
 * Handles the INIT/INIT-ACK handshake at the start of a file transfer session.
 */
public class InitHandshakeHandler extends SimpleChannelInboundHandler<InitMessage> {

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, InitMessage msg) throws Exception {
        // TODO: Validate init params, create session state, respond with InitAck
        throw new UnsupportedOperationException("InitHandshakeHandler not yet implemented");
    }
}
