package com.reto.ms_tecnologia.domain.rules;

import reactor.core.publisher.Mono;

public final class TecnologiaRules {

    private TecnologiaRules() {
    }

    public static Mono<Void> validarNombre(String nombre) {
        return Mono.empty();
    }

    public static Mono<Void> validarDescripcion(String descripcion) {
        return Mono.empty();
    }
}


