package com.reto.ms_tecnologia.domain.rules;

import org.junit.jupiter.api.Test;
import com.reto.ms_tecnologia.domain.exception.ValidationException;
import reactor.test.StepVerifier;

class TecnologiaRulesTest {

    @Test
    void nombreConMasDe50CaracteresDebeFallar() {
        String largo = "a".repeat(51);
        StepVerifier.create(TecnologiaRules.validarNombre(largo))
                .expectError(ValidationException.class)
                .verify();
    }

    @Test
    void descripcionConMasDe90CaracteresDebeFallar() {
        String largo = "a".repeat(91);
        StepVerifier.create(TecnologiaRules.validarDescripcion(largo))
                .expectError(ValidationException.class)
                .verify();
    }
}


