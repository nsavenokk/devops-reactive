package ua.com.devopsreactive.devopsreactive.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.devopsreactive.devopsreactive.entity.ReleaseArtifact;
import ua.com.devopsreactive.devopsreactive.repository.ReleaseArtifactRepository;

@Service
@RequiredArgsConstructor
public class ReleaseArtifactService {

    private final ReleaseArtifactRepository repository;

    public Flux<ReleaseArtifact> findAll() {
        return repository.findAll();
    }

    public Mono<ReleaseArtifact> findById(Long id) {
        return repository.findById(id);
    }

    public Mono<ReleaseArtifact> create(ReleaseArtifact artifact) {
        artifact.setId(null);
        return repository.save(artifact);
    }

    public Mono<ReleaseArtifact> update(Long id, ReleaseArtifact artifact) {
        return repository.findById(id)
                .flatMap(existing -> {
                    existing.setArtifactName(artifact.getArtifactName());
                    existing.setTag(artifact.getTag());
                    existing.setRegistryUrl(artifact.getRegistryUrl());
                    existing.setSizeMb(artifact.getSizeMb());
                    existing.setPipelineRunId(artifact.getPipelineRunId());
                    return repository.save(existing);
                });
    }

    public Mono<Void> deleteById(Long id) {
        return repository.deleteById(id);
    }
}