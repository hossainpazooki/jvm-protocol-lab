package com.hossain.protocol.handler;

import io.micrometer.core.instrument.MeterRegistry;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;

/**
 * Records protocol-level metrics (packets sent/received, retransmissions,
 * throughput, RTT) via Micrometer.
 */
public class MetricsHandler extends ChannelDuplexHandler {

    private final MeterRegistry meterRegistry;

    public MetricsHandler(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
    }

    @Override
    public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
        // TODO: Increment receive counters
        ctx.fireChannelRead(msg);
    }

    @Override
    public void write(ChannelHandlerContext ctx, Object msg, ChannelPromise promise) throws Exception {
        // TODO: Increment send counters
        ctx.write(msg, promise);
    }
}
