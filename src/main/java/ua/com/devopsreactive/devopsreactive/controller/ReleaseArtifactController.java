package ua.com.devopsreactive.devopsreactive.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.devopsreactive.devopsreactive.entity.ReleaseArtifact;
import ua.com.devopsreactive.devopsreactive.service.ReleaseArtifactService;

@RestController
@RequestMapping("/api/artifacts")
@RequiredArgsConstructor
public class ReleaseArtifactController {

    private final ReleaseArtifactService service;

    @GetMapping
    public Flux<ReleaseArtifact> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<ReleaseArtifact> getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ReleaseArtifact> create(@RequestBody ReleaseArtifact artifact) {
        return service.create(artifact);
    }

    @PutMapping("/{id}")
    public Mono<ReleaseArtifact> update(@PathVariable Long id, @RequestBody ReleaseArtifact artifact) {
        return service.update(id, artifact);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable Long id) {
        return service.deleteById(id);
    }
}