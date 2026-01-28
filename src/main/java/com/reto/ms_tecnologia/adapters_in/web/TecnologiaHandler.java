package com.reto.ms_tecnologia.adapters_in.web;

import com.reto.ms_tecnologia.application.usecase.CreateTecnologiaUseCase;
import com.reto.ms_tecnologia.application.usecase.GetTecnologiaByIdUseCase;
import com.reto.ms_tecnologia.application.usecase.ListTecnologiasUseCase;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
public class TecnologiaHandler {

    private final CreateTecnologiaUseCase createTecnologiaUseCase;
    private final GetTecnologiaByIdUseCase getTecnologiaByIdUseCase;
    private final ListTecnologiasUseCase listTecnologiasUseCase;

    public TecnologiaHandler(
            CreateTecnologiaUseCase createTecnologiaUseCase,
            GetTecnologiaByIdUseCase getTecnologiaByIdUseCase,
            ListTecnologiasUseCase listTecnologiasUseCase
    ) {
        this.createTecnologiaUseCase = createTecnologiaUseCase;
        this.getTecnologiaByIdUseCase = getTecnologiaByIdUseCase;
        this.listTecnologiasUseCase = listTecnologiasUseCase;
    }

    public Mono<ServerResponse> create(ServerRequest request) {
        if (createTecnologiaUseCase == null || request == null) {
            return ServerResponse.status(501).contentType(MediaType.APPLICATION_JSON).build();
        }
        return ServerResponse.status(501).contentType(MediaType.APPLICATION_JSON).build();
    }

    public Mono<ServerResponse> getById(ServerRequest request) {
        if (getTecnologiaByIdUseCase == null || request == null) {
            return ServerResponse.status(501).contentType(MediaType.APPLICATION_JSON).build();
        }
        return ServerResponse.status(501).contentType(MediaType.APPLICATION_JSON).build();
    }

    public Mono<ServerResponse> list(ServerRequest request) {
        if (listTecnologiasUseCase == null || request == null) {
            return ServerResponse.status(501).contentType(MediaType.APPLICATION_JSON).build();
        }
        return ServerResponse.status(501).contentType(MediaType.APPLICATION_JSON).build();
    }
}


