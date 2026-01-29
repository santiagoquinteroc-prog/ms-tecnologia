package com.reto.ms_tecnologia.application.usecase;

import com.reto.ms_tecnologia.application.ports.out.RepositorioTecnologiaPort;
import com.reto.ms_tecnologia.domain.exception.DuplicateException;
import com.reto.ms_tecnologia.domain.exception.ValidationException;
import com.reto.ms_tecnologia.domain.model.Tecnologia;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

class CreateTecnologiaUseCaseTest {

    private RepositorioTecnologiaPort repositorioTecnologiaPort;
    private CreateTecnologiaUseCase useCase;

    @BeforeEach
    void setUp() {
        repositorioTecnologiaPort = Mockito.mock(RepositorioTecnologiaPort.class);
        Mockito.when(repositorioTecnologiaPort.existsByNombre(Mockito.anyString()))
                .thenReturn(Mono.just(false));
        useCase = new CreateTecnologiaUseCase(repositorioTecnologiaPort);
    }

    @Test
    void nombreConMasDe50CaracteresLanzaValidationException() {
        Tecnologia tecnologia = new Tecnologia(null, "a".repeat(51), "desc");

        StepVerifier.create(useCase.execute(tecnologia))
                .expectError(ValidationException.class)
                .verify();
    }

    @Test
    void descripcionConMasDe90CaracteresLanzaValidationException() {
        Tecnologia tecnologia = new Tecnologia(null, "Java", "a".repeat(91));

        StepVerifier.create(useCase.execute(tecnologia))
                .expectError(ValidationException.class)
                .verify();
    }

    @Test
    void nombreDuplicadoLanzaDuplicateException() {
        Tecnologia tecnologia = new Tecnologia(null, "Java", "desc");
        Mockito.when(repositorioTecnologiaPort.existsByNombre("Java"))
                .thenReturn(Mono.just(true));

        StepVerifier.create(useCase.execute(tecnologia))
                .expectError(DuplicateException.class)
                .verify();
    }
}


