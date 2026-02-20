package com.hossain.protocol.config;

import com.typesafe.config.Config;
import com.typesafe.config.ConfigFactory;

/**
 * Binds Typesafe Config values to protocol parameters.
 */
public class ProtocolConfig {

    private final int chunkSize;
    private final int maxRetransmissions;
    private final int initialWindowSize;
    private final int receiverBufferSize;
    private final long sessionTimeoutMs;

    public ProtocolConfig() {
        this(ConfigFactory.load());
    }

    public ProtocolConfig(Config config) {
        Config proto = config.getConfig("protocol");
        this.chunkSize = proto.getInt("chunk-size");
        this.maxRetransmissions = proto.getInt("max-retransmissions");
        this.initialWindowSize = proto.getInt("initial-window-size");
        this.receiverBufferSize = proto.getInt("receiver-buffer-size");
        this.sessionTimeoutMs = proto.getDuration("session-timeout").toMillis();
    }

    public int chunkSize() { return chunkSize; }
    public int maxRetransmissions() { return maxRetransmissions; }
    public int initialWindowSize() { return initialWindowSize; }
    public int receiverBufferSize() { return receiverBufferSize; }
    public long sessionTimeoutMs() { return sessionTimeoutMs; }
}
