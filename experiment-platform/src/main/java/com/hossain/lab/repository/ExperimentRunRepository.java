package com.hossain.lab.repository;

import com.hossain.lab.entity.ExperimentRun;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExperimentRunRepository extends JpaRepository<ExperimentRun, Long> {

    List<ExperimentRun> findByExperimentId(Long experimentId);
}
