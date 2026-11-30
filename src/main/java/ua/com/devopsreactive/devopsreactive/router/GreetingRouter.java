package ua.com.devopsreactive.devopsreactive.router;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;
import ua.com.devopsreactive.devopsreactive.handler.GreetingHandler;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;

@Configuration(proxyBeanMethods = false)
public class GreetingRouter {

    @Bean
    public RouterFunction<ServerResponse> route(GreetingHandler greetingHandler) {
        return RouterFunctions
                .route(GET("/"), greetingHandler::hello)
                .andRoute(GET("/users"), greetingHandler::users)
                .andRoute(GET("/admin"), greetingHandler::admin)
                .andRoute(POST("/registration"), greetingHandler::register);
    }
}
