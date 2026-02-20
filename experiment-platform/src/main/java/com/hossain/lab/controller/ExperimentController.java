package com.hossain.lab.controller;

import com.hossain.lab.dto.ComparisonReport;
import com.hossain.lab.dto.ExperimentRequest;
import com.hossain.lab.dto.ExperimentResponse;
import com.hossain.lab.service.ExperimentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/experiments")
public class ExperimentController {

    private final ExperimentService service;

    public ExperimentController(ExperimentService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ExperimentResponse create(@Valid @RequestBody ExperimentRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<ExperimentResponse> list() {
        return service.listAll();
    }

    @GetMapping("/{id}")
    public ExperimentResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/compare")
    public ComparisonReport compare(
            @RequestParam List<String> algorithms,
            @RequestParam double lossRate) {
        return service.compare(algorithms, lossRate);
    }
}
