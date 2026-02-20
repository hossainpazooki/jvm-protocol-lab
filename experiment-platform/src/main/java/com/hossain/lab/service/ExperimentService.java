package com.hossain.lab.service;

import com.hossain.lab.dto.ComparisonReport;
import com.hossain.lab.dto.ExperimentRequest;
import com.hossain.lab.dto.ExperimentResponse;
import com.hossain.lab.entity.Experiment;
import com.hossain.lab.mapper.ExperimentMapper;
import com.hossain.lab.repository.ExperimentRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ExperimentService {

    private final ExperimentRepository experimentRepository;
    private final ExperimentMapper mapper;
    private final ExperimentRunner runner;

    public ExperimentService(ExperimentRepository experimentRepository,
                             ExperimentMapper mapper,
                             ExperimentRunner runner) {
        this.experimentRepository = experimentRepository;
        this.mapper = mapper;
        this.runner = runner;
    }

    @CacheEvict(value = "experiments", allEntries = true)
    public ExperimentResponse create(ExperimentRequest request) {
        Experiment experiment = mapper.toEntity(request);
        experiment = experimentRepository.save(experiment);
        runner.execute(experiment, request.runs());
        return mapper.toResponse(experimentRepository.findById(experiment.getId()).orElseThrow());
    }

    @Cacheable("experiments")
    @Transactional(readOnly = true)
    public List<ExperimentResponse> listAll() {
        return experimentRepository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ExperimentResponse getById(Long id) {
        return mapper.toResponse(
                experimentRepository.findById(id)
                        .orElseThrow(() -> new IllegalArgumentException("Experiment not found: " + id)));
    }

    @Transactional(readOnly = true)
    public ComparisonReport compare(List<String> algorithms, double lossRate) {
        // TODO: Query experiments by algorithms and loss rate, compute aggregate stats
        throw new UnsupportedOperationException("Comparison not yet implemented");
    }
}
