package com.hossain.bench;

import com.hossain.protocol.congestion.*;
import org.openjdk.jmh.annotations.*;

import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.Throughput)
@OutputTimeUnit(TimeUnit.SECONDS)
@State(Scope.Thread)
@Warmup(iterations = 3, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(2)
public class CongestionComparison {

    @Param({"reno", "veno", "cubic"})
    private String algorithm;

    private CongestionStrategy strategy;

    @Setup
    public void setup() {
        strategy = switch (algorithm) {
            case "reno" -> new RenoStrategy();
            case "veno" -> new VenoStrategy();
            case "cubic" -> new CubicStrategy();
            default -> throw new IllegalArgumentException("Unknown algorithm: " + algorithm);
        };
    }

    @Benchmark
    public CongestionState measureAckProcessing() {
        var state = CongestionState.initial();
        for (int i = 0; i < 1000; i++) {
            state = strategy.onAck(state);
        }
        return state;
    }
}
