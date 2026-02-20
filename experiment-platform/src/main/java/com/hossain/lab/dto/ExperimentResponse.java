package com.hossain.lab.dto;

import java.time.Instant;
import java.util.List;

public record ExperimentResponse(
        Long id,
        String name,
        String algorithm,
        double lossRate,
        long fileSizeBytes,
        Instant createdAt,
        List<RunSummary> runs
) {
    public record RunSummary(
            int runNumber,
            double throughputMbps,
            long totalRetransmissions,
            double avgRttMs,
            long durationMs
    ) {}
}
