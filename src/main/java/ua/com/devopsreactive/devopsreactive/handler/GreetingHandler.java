package ua.com.devopsreactive.devopsreactive.handler;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.devopsreactive.devopsreactive.entity.Client;
import ua.com.devopsreactive.devopsreactive.entity.DeploymentTask;
import ua.com.devopsreactive.devopsreactive.entity.Greeting;
import ua.com.devopsreactive.devopsreactive.entity.PipelineRun;

@Component
public class GreetingHandler {

    public Mono<ServerResponse> hello(ServerRequest request) {
        return ServerResponse
                .ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(new Greeting("Hello, Spring")));
    }

    public Mono<ServerResponse> home(ServerRequest request) {
        return ServerResponse
                .ok()
                .contentType(MediaType.TEXT_PLAIN)
                .body(BodyInserters.fromValue("Main page!"));
    }

    public Mono<ServerResponse> getClients(ServerRequest request) {
        String start = request
                .queryParam("start")
                .orElse("0");
        Flux<Client> clients = Flux.just(
                        new Client(1L, "Vasya", "Pypkin", 18),
                        new Client(2L, "Iva", "Pypkina", 19),
                        new Client(3L, "Inna", "Pypkina", 20)
                )
                .skip(Long.parseLong(start))
                .take(2);
        return ServerResponse
                .ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(clients, Client.class);
    }

    public Mono<ServerResponse> getPipelines(ServerRequest request) {
        Flux<PipelineRun> pipelines = Flux.just(
                new PipelineRun(101L, "auth-service", "main", "SUCCESS", 84),
                new PipelineRun(102L, "billing-api", "develop", "RUNNING", 42),
                new PipelineRun(103L, "worker-queue", "release/1.4", "FAILED", 119)
        );
        return ServerResponse
                .ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(pipelines, PipelineRun.class);
    }

    public Mono<ServerResponse> getDeployments(ServerRequest request) {
        Flux<DeploymentTask> deployments = Flux.just(
                new DeploymentTask(201L, "staging", "v1.4.0-rc1", "ci-bot", true, 1L),
                new DeploymentTask(202L, "production", "v1.3.2", "release-mgr", true, 2L)
        );
        return ServerResponse
                .ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(deployments, DeploymentTask.class);
    }
}