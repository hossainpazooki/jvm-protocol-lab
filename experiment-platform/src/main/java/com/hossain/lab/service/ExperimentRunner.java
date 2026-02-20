package com.hossain.lab.service;

import com.hossain.lab.entity.Experiment;
import com.hossain.lab.entity.ExperimentRun;
import com.hossain.lab.repository.ExperimentRunRepository;
import org.springframework.stereotype.Component;

import java.time.Instant;

/**
 * Orchestrates sender/receiver via protocol-core to execute experiment runs.
 * Each run transfers a synthetic file with the configured algorithm and loss rate.
 */
@Component
public class ExperimentRunner {

    private final ExperimentRunRepository runRepository;

    public ExperimentRunner(ExperimentRunRepository runRepository) {
        this.runRepository = runRepository;
    }

    public void execute(Experiment experiment, int numberOfRuns) {
        for (int i = 1; i <= numberOfRuns; i++) {
            var run = new ExperimentRun();
            run.setExperiment(experiment);
            run.setRunNumber(i);
            // TODO: Execute actual protocol transfer, capture metrics
            run.setThroughputMbps(0);
            run.setTotalRetransmissions(0);
            run.setAvgRttMs(0);
            run.setDurationMs(0);
            run.setCwndTrace("[]");
            run.setCompletedAt(Instant.now());
            runRepository.save(run);
        }
    }
}
