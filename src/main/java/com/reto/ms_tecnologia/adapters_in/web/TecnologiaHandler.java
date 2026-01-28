package com.reto.ms_tecnologia.adapters_in.web;

import com.reto.ms_tecnologia.application.usecase.CreateTecnologiaUseCase;
import com.reto.ms_tecnologia.application.usecase.GetTecnologiaByIdUseCase;
import com.reto.ms_tecnologia.application.usecase.ListTecnologiasUseCase;
import com.reto.ms_tecnologia.domain.exception.ValidationException;
import com.reto.ms_tecnologia.adapters_in.web.dto.TecnologiaCreateRequest;
import com.reto.ms_tecnologia.adapters_in.web.dto.TecnologiaResponse;
import com.reto.ms_tecnologia.adapters_in.web.mapper.TecnologiaWebMapper;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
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
    private final Validator validator;

    public TecnologiaHandler(
            CreateTecnologiaUseCase createTecnologiaUseCase,
            GetTecnologiaByIdUseCase getTecnologiaByIdUseCase,
            ListTecnologiasUseCase listTecnologiasUseCase,
            Validator validator
    ) {
        this.createTecnologiaUseCase = createTecnologiaUseCase;
        this.getTecnologiaByIdUseCase = getTecnologiaByIdUseCase;
        this.listTecnologiasUseCase = listTecnologiasUseCase;
        this.validator = validator;
    }

    public Mono<ServerResponse> create(ServerRequest request) {
        return request.bodyToMono(TecnologiaCreateRequest.class)
                .flatMap(this::validateRequest)
                .map(TecnologiaWebMapper::toDomain)
                .flatMap(createTecnologiaUseCase::execute)
                .map(TecnologiaWebMapper::toResponse)
                .flatMap(response -> ServerResponse.created(request.uriBuilder().path("/{id}").build(response.getId()))
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(response));
    }

    public Mono<ServerResponse> getById(ServerRequest request) {
        String idParam = request.pathVariable("id");
        Long id;
        try {
            id = Long.valueOf(idParam);
        } catch (NumberFormatException e) {
            return Mono.error(new ValidationException("El id debe ser numérico"));
        }
        return getTecnologiaByIdUseCase.execute(id)
                .map(TecnologiaWebMapper::toResponse)
                .flatMap(response -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(response));
    }

    public Mono<ServerResponse> list(ServerRequest request) {
        int page = parseIntOrDefault(request.queryParam("page").orElse("0"), 0);
        int size = parseIntOrDefault(request.queryParam("size").orElse("10"), 10);
        String sortParam = request.queryParam("sort").orElse("nombre,asc");
        String[] sortParts = sortParam.split(",");
        String sortBy = sortParts[0];
        boolean asc = sortParts.length < 2 || !"desc".equalsIgnoreCase(sortParts[1]);
        if (page < 0 || size <= 0) {
            return Mono.error(new ValidationException("Parámetros de paginación inválidos"));
        }
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(listTecnologiasUseCase.execute(page, size, sortBy, asc)
                        .map(TecnologiaWebMapper::toResponse), TecnologiaResponse.class);
    }

    private Mono<TecnologiaCreateRequest> validateRequest(TecnologiaCreateRequest request) {
        var violations = validator.validate(request);
        if (!violations.isEmpty()) {
            String message = violations.stream()
                    .map(ConstraintViolation::getMessage)
                    .findFirst()
                    .orElse("Datos inválidos");
            return Mono.error(new ValidationException(message));
        }
        return Mono.just(request);
    }

    private int parseIntOrDefault(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}


