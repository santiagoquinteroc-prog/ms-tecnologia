package com.reto.ms_tecnologia.domain.rules;

import com.reto.ms_tecnologia.domain.exception.ValidationException;
import reactor.core.publisher.Mono;

public final class TecnologiaRules {

    private TecnologiaRules() {
    }

    public static Mono<Void> validarNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return Mono.error(new ValidationException("El nombre es requerido"));
        }
        if (nombre.length() > 50) {
            return Mono.error(new ValidationException("El nombre debe tener máximo 50 caracteres"));
        }
        return Mono.empty();
    }

    public static Mono<Void> validarDescripcion(String descripcion) {
        if (descripcion == null || descripcion.isBlank()) {
            return Mono.error(new ValidationException("La descripción es requerida"));
        }
        if (descripcion.length() > 90) {
            return Mono.error(new ValidationException("La descripción debe tener máximo 90 caracteres"));
        }
        return Mono.empty();
    }
}


