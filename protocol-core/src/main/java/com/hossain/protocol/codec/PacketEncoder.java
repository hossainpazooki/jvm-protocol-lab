package com.hossain.protocol.codec;

import com.hossain.protocol.message.ProtocolMessage;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageEncoder;

import java.util.List;

/**
 * Encodes typed {@link ProtocolMessage} instances into {@link ByteBuf} datagrams.
 */
public class PacketEncoder extends MessageToMessageEncoder<ProtocolMessage> {

    @Override
    protected void encode(ChannelHandlerContext ctx, ProtocolMessage msg, List<Object> out) throws Exception {
        // TODO: Pattern-match on sealed type, serialize fields to ByteBuf
        throw new UnsupportedOperationException("PacketEncoder not yet implemented");
    }
}
