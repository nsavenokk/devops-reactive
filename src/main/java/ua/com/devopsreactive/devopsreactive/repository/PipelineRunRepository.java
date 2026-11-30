package ua.com.devopsreactive.devopsreactive.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import ua.com.devopsreactive.devopsreactive.entity.PipelineRun;

public interface PipelineRunRepository extends ReactiveCrudRepository<PipelineRun, Long> {
}