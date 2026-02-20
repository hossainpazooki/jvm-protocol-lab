package com.hossain.lab.dto;

import java.util.List;
import java.util.Map;

public record ComparisonReport(
        List<String> algorithms,
        double lossRate,
        Map<String, AlgorithmStats> results
) {
    public record AlgorithmStats(
            double avgThroughputMbps,
            double avgRetransmissions,
            double avgRttMs,
            double avgDurationMs
    ) {}
}
