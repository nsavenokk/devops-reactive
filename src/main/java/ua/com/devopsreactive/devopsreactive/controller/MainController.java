package ua.com.devopsreactive.devopsreactive.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.devopsreactive.devopsreactive.entity.Message;
import ua.com.devopsreactive.devopsreactive.service.MessageService;

@RestController
@RequestMapping("/controller")
@RequiredArgsConstructor
public class MainController {

    private final MessageService messageService;

    @GetMapping
    public Flux<Message> list(
            @RequestParam(defaultValue = "0") Long start,
            @RequestParam(defaultValue = "3") Long count) {
        return messageService.list()
                .skip(start)
                .take(count);
    }

    @PostMapping
    public Mono<Message> create(@RequestBody Message message) {
        return messageService.addOne(message);
    }
}