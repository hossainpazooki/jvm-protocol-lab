package com.hossain.lab.service;

import com.hossain.lab.mapper.ExperimentMapper;
import com.hossain.lab.repository.ExperimentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ExperimentServiceTest {

    @Mock
    private ExperimentRepository experimentRepository;

    @Mock
    private ExperimentMapper mapper;

    @Mock
    private ExperimentRunner runner;

    @InjectMocks
    private ExperimentService service;

    @Test
    void shouldListAllExperiments() {
        // TODO: Set up mock data, verify service returns mapped responses
    }
}
