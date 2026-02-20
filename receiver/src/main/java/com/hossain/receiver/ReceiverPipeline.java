package com.hossain.receiver;

import com.hossain.protocol.codec.PacketDecoder;
import com.hossain.protocol.codec.PacketEncoder;
import com.hossain.protocol.handler.FileAssemblyHandler;
import com.hossain.protocol.handler.InitHandshakeHandler;
import com.hossain.protocol.handler.SelectiveAckHandler;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.DatagramChannel;
import io.netty.channel.socket.nio.NioDatagramChannel;

/**
 * Configures the Netty receiver pipeline with codec, handshake,
 * selective ACK, and file assembly handlers.
 */
public class ReceiverPipeline {

    public Bootstrap build(int port) {
        return new Bootstrap()
                .group(new NioEventLoopGroup())
                .channel(NioDatagramChannel.class)
                .handler(new ChannelInitializer<DatagramChannel>() {
                    @Override
                    protected void initChannel(DatagramChannel ch) {
                        ch.pipeline()
                                .addLast(new PacketDecoder())
                                .addLast(new PacketEncoder())
                                .addLast(new InitHandshakeHandler())
                                .addLast(new SelectiveAckHandler())
                                .addLast(new FileAssemblyHandler());
                    }
                });
    }
}
