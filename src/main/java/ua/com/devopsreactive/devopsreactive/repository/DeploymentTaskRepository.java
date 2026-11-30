package ua.com.devopsreactive.devopsreactive.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import ua.com.devopsreactive.devopsreactive.entity.DeploymentTask;

public interface DeploymentTaskRepository extends ReactiveCrudRepository<DeploymentTask, Long> {
}