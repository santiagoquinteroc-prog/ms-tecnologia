package com.reto.ms_tecnologia.adapters_in.web;

import com.reto.ms_tecnologia.adapters_in.web.dto.TecnologiaCreateRequest;
import com.reto.ms_tecnologia.adapters_in.web.dto.TecnologiaResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMethod;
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
    @RouterOperations({
            @RouterOperation(
                    path = "/tecnologias",
                    produces = {MediaType.APPLICATION_JSON_VALUE},
                    method = RequestMethod.POST,
                    beanClass = TecnologiaHandler.class,
                    beanMethod = "create",
                    operation = @Operation(
                            operationId = "createTecnologia",
                            summary = "Crear tecnología",
                            tags = {"Tecnologias"},
                            requestBody = @RequestBody(
                                    required = true,
                                    content = @Content(schema = @Schema(implementation = TecnologiaCreateRequest.class))
                            ),
                            responses = {
                                    @ApiResponse(responseCode = "201", description = "Creado",
                                            content = @Content(schema = @Schema(implementation = TecnologiaResponse.class))),
                                    @ApiResponse(responseCode = "400", description = "Solicitud inválida"),
                                    @ApiResponse(responseCode = "409", description = "Duplicado")
                            }
                    )
            ),
            @RouterOperation(
                    path = "/tecnologias/{id}",
                    produces = {MediaType.APPLICATION_JSON_VALUE},
                    method = RequestMethod.GET,
                    beanClass = TecnologiaHandler.class,
                    beanMethod = "getById",
                    operation = @Operation(
                            operationId = "getTecnologiaById",
                            summary = "Obtener tecnología por id",
                            tags = {"Tecnologias"},
                            responses = {
                                    @ApiResponse(responseCode = "200", description = "OK",
                                            content = @Content(schema = @Schema(implementation = TecnologiaResponse.class))),
                                    @ApiResponse(responseCode = "404", description = "No encontrado")
                            }
                    )
            ),
            @RouterOperation(
                    path = "/tecnologias",
                    produces = {MediaType.APPLICATION_JSON_VALUE},
                    method = RequestMethod.GET,
                    beanClass = TecnologiaHandler.class,
                    beanMethod = "list",
                    operation = @Operation(
                            operationId = "listTecnologias",
                            summary = "Listar tecnologías",
                            tags = {"Tecnologias"},
                            responses = {
                                    @ApiResponse(responseCode = "200", description = "OK",
                                            content = @Content(schema = @Schema(implementation = TecnologiaResponse.class)))
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> tecnologiaRoutes(TecnologiaHandler handler) {
        return RouterFunctions
                .nest(path("/tecnologias"),
                        RouterFunctions.route(POST("").and(accept(MediaType.APPLICATION_JSON)), handler::create)
                                .andRoute(GET("/{id}"), handler::getById)
                                .andRoute(GET(""), handler::list)
                );
    }
}


