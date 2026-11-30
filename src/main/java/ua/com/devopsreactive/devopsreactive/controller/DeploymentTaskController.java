package ua.com.devopsreactive.devopsreactive.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.devopsreactive.devopsreactive.entity.DeploymentTask;
import ua.com.devopsreactive.devopsreactive.service.DeploymentTaskService;

@RestController
@RequestMapping("/api/deployments")
@RequiredArgsConstructor
public class DeploymentTaskController {

    private final DeploymentTaskService service;

    @GetMapping
    public Flux<DeploymentTask> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<DeploymentTask> getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<DeploymentTask> create(@RequestBody DeploymentTask task) {
        return service.create(task);
    }

    @PutMapping("/{id}")
    public Mono<DeploymentTask> update(@PathVariable Long id, @RequestBody DeploymentTask task) {
        return service.update(id, task);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable Long id) {
        return service.deleteById(id);
    }
}