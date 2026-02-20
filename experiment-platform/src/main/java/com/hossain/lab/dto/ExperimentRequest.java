package com.hossain.lab.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record ExperimentRequest(
        @NotBlank String name,
        @NotBlank String algorithm,
        double lossRate,
        @Positive long fileSizeBytes,
        @Positive int runs
) {}
