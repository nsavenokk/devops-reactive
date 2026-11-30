package ua.com.devopsreactive.devopsreactive.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import ua.com.devopsreactive.devopsreactive.entity.Message;

public interface MessageRepository extends ReactiveCrudRepository<Message, Long> {
}