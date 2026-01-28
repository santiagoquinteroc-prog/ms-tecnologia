package com.reto.ms_tecnologia.domain.rules;

import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;

class TecnologiaRulesTest {

    @Test
    void validarNombre_todo_placeholder() {
        StepVerifier.create(TecnologiaRules.validarNombre("java"))
                .verifyComplete();
    }
}


