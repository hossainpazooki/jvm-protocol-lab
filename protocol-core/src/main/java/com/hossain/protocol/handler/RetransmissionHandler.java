package com.hossain.protocol.handler;

import com.hossain.protocol.congestion.CongestionStrategy;
import com.hossain.protocol.timer.RttEstimator;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;

/**
 * Manages retransmission timers and triggers resends based on RTO expiry
 * or bitmap-indicated losses. Delegates congestion decisions to {@link CongestionStrategy}.
 */
public class RetransmissionHandler extends ChannelInboundHandlerAdapter {

    private final CongestionStrategy congestionStrategy;
    private final RttEstimator rttEstimator;

    public RetransmissionHandler(CongestionStrategy congestionStrategy, RttEstimator rttEstimator) {
        this.congestionStrategy = congestionStrategy;
        this.rttEstimator = rttEstimator;
    }

    @Override
    public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
        // TODO: Handle ACK responses, update RTT estimates, adjust congestion window
        ctx.fireChannelRead(msg);
    }
}
