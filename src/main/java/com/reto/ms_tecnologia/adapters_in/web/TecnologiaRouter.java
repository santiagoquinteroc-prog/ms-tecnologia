package com.reto.ms_tecnologia.adapters_in.web;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.accept;
import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RequestPredicates.path;

@Configuration
public class TecnologiaRouter {

    @Bean
    public RouterFunction<ServerResponse> tecnologiaRoutes(TecnologiaHandler handler) {
        return RouterFunctions
                .nest(path("/api/tecnologias"),
                        RouterFunctions.route(POST("").and(accept(MediaType.APPLICATION_JSON)), handler::create)
                                .andRoute(GET("/{id}"), handler::getById)
                                .andRoute(GET(""), handler::list)
                );
    }
}


