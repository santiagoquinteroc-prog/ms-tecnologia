package com.reto.ms_tecnologia.application.usecase;

import com.reto.ms_tecnologia.application.ports.out.RepositorioTecnologiaPort;
import com.reto.ms_tecnologia.domain.model.Tecnologia;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class CreateTecnologiaUseCase {

    @SuppressWarnings("unused")
    private final RepositorioTecnologiaPort repositorioTecnologiaPort;

    public Mono<Tecnologia> execute(Tecnologia tecnologia) {
        return Mono.error(new UnsupportedOperationException("Not implemented"));
    }
}


