package com.hossain.bench;

import org.openjdk.jmh.annotations.*;

import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.Throughput)
@OutputTimeUnit(TimeUnit.SECONDS)
@State(Scope.Thread)
@Warmup(iterations = 3, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(2)
public class ThroughputBenchmark {

    @Benchmark
    public void measurePacketThroughput() {
        // TODO: Send packets through protocol pipeline, measure throughput
    }
}
