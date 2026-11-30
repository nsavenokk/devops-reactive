package ua.com.devopsreactive.devopsreactive.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import ua.com.devopsreactive.devopsreactive.entity.ReleaseArtifact;

public interface ReleaseArtifactRepository extends ReactiveCrudRepository<ReleaseArtifact, Long> {
}