package ua.com.devopsreactive.devopsreactive.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.devopsreactive.devopsreactive.entity.DeploymentTask;
import ua.com.devopsreactive.devopsreactive.repository.DeploymentTaskRepository;

@Service
@RequiredArgsConstructor
public class DeploymentTaskService {

    private final DeploymentTaskRepository repository;

    public Flux<DeploymentTask> findAll() {
        return repository.findAll();
    }

    public Mono<DeploymentTask> findById(Long id) {
        return repository.findById(id);
    }

    public Mono<DeploymentTask> create(DeploymentTask task) {
        task.setId(null);
        if (task.getApproved() == null) {
            task.setApproved(false);
        }
        return repository.save(task);
    }

    public Mono<DeploymentTask> update(Long id, DeploymentTask task) {
        return repository.findById(id)
                .flatMap(existing -> {
                    existing.setEnvironment(task.getEnvironment());
                    existing.setVersion(task.getVersion());
                    existing.setDeployedBy(task.getDeployedBy());
                    existing.setApproved(task.getApproved());
                    existing.setArtifactId(task.getArtifactId());
                    return repository.save(existing);
                });
    }

    public Mono<Void> deleteById(Long id) {
        return repository.deleteById(id);
    }
}