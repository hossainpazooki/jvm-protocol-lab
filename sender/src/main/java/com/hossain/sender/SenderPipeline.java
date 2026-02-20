package com.hossain.sender;

import com.hossain.protocol.codec.PacketDecoder;
import com.hossain.protocol.codec.PacketEncoder;
import com.hossain.protocol.congestion.CongestionStrategy;
import com.hossain.protocol.handler.MetricsHandler;
import com.hossain.protocol.handler.RetransmissionHandler;
import com.hossain.protocol.timer.RttEstimator;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.DatagramChannel;
import io.netty.channel.socket.nio.NioDatagramChannel;

/**
 * Configures the Netty sender pipeline with codec, congestion control,
 * retransmission, and metrics handlers.
 */
public class SenderPipeline {

    public Bootstrap build(CongestionStrategy strategy, RttEstimator rttEstimator) {
        return new Bootstrap()
                .group(new NioEventLoopGroup())
                .channel(NioDatagramChannel.class)
                .handler(new ChannelInitializer<DatagramChannel>() {
                    @Override
                    protected void initChannel(DatagramChannel ch) {
                        ch.pipeline()
                                .addLast(new PacketDecoder())
                                .addLast(new PacketEncoder())
                                .addLast(new RetransmissionHandler(strategy, rttEstimator));
                    }
                });
    }
}
