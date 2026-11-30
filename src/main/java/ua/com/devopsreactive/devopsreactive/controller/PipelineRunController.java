package ua.com.devopsreactive.devopsreactive.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.devopsreactive.devopsreactive.entity.PipelineRun;
import ua.com.devopsreactive.devopsreactive.service.PipelineRunService;

@RestController
@RequestMapping("/api/pipelines")
@RequiredArgsConstructor
public class PipelineRunController {

    private final PipelineRunService service;

    @GetMapping
    public Flux<PipelineRun> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<PipelineRun> getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<PipelineRun> create(@RequestBody PipelineRun run) {
        return service.create(run);
    }

    @PutMapping("/{id}")
    public Mono<PipelineRun> update(@PathVariable Long id, @RequestBody PipelineRun run) {
        return service.update(id, run);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable Long id) {
        return service.deleteById(id);
    }
}