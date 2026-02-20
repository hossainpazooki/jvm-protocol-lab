package com.hossain.lab.mapper;

import com.hossain.lab.dto.ExperimentRequest;
import com.hossain.lab.dto.ExperimentResponse;
import com.hossain.lab.entity.Experiment;
import com.hossain.lab.entity.ExperimentRun;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ExperimentMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "runs", ignore = true)
    Experiment toEntity(ExperimentRequest request);

    ExperimentResponse toResponse(Experiment entity);

    ExperimentResponse.RunSummary toRunSummary(ExperimentRun run);
}
