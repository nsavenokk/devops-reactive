package ua.com.devopsreactive.devopsreactive.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.devopsreactive.devopsreactive.entity.PipelineRun;
import ua.com.devopsreactive.devopsreactive.repository.PipelineRunRepository;

@Service
@RequiredArgsConstructor
public class PipelineRunService {

    private final PipelineRunRepository repository;

    public Flux<PipelineRun> findAll() {
        return repository.findAll();
    }

    public Mono<PipelineRun> findById(Long id) {
        return repository.findById(id);
    }

    public Mono<PipelineRun> create(PipelineRun run) {
        run.setId(null);
        return repository.save(run);
    }

    public Mono<PipelineRun> update(Long id, PipelineRun run) {
        return repository.findById(id)
                .flatMap(existing -> {
                    existing.setServiceName(run.getServiceName());
                    existing.setBranch(run.getBranch());
                    existing.setStatus(run.getStatus());
                    existing.setDurationSeconds(run.getDurationSeconds());
                    return repository.save(existing);
                });
    }

    public Mono<Void> deleteById(Long id) {
        return repository.deleteById(id);
    }
}