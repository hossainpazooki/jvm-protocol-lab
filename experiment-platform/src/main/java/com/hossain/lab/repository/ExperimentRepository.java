package com.hossain.lab.repository;

import com.hossain.lab.entity.Experiment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExperimentRepository extends JpaRepository<Experiment, Long> {

    List<Experiment> findByAlgorithm(String algorithm);

    List<Experiment> findByLossRate(double lossRate);
}
