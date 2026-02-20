package com.hossain.protocol.codec;

import com.hossain.protocol.message.ProtocolMessage;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageDecoder;

import java.util.List;

/**
 * Decodes incoming {@link ByteBuf} datagrams into typed {@link ProtocolMessage} instances.
 */
public class PacketDecoder extends MessageToMessageDecoder<ByteBuf> {

    @Override
    protected void decode(ChannelHandlerContext ctx, ByteBuf msg, List<Object> out) throws Exception {
        // TODO: Read message type byte, dispatch to appropriate record constructor
        throw new UnsupportedOperationException("PacketDecoder not yet implemented");
    }
}
