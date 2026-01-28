package com.reto.ms_tecnologia.application.usecase;

import com.reto.ms_tecnologia.application.ports.out.RepositorioTecnologiaPort;
import com.reto.ms_tecnologia.domain.model.Tecnologia;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;

@RequiredArgsConstructor
public class ListTecnologiasUseCase {

    @SuppressWarnings("unused")
    private final RepositorioTecnologiaPort repositorioTecnologiaPort;

    public Flux<Tecnologia> execute() {
        return Flux.error(new UnsupportedOperationException("Not implemented"));
    }
}


