package com.reto.ms_tecnologia.application.usecase;

import com.reto.ms_tecnologia.application.ports.out.RepositorioTecnologiaPort;
import com.reto.ms_tecnologia.domain.exception.NotFoundException;
import com.reto.ms_tecnologia.domain.model.Tecnologia;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class GetTecnologiaByIdUseCase {

    @SuppressWarnings("unused")
    private final RepositorioTecnologiaPort repositorioTecnologiaPort;

    public Mono<Tecnologia> execute(Long id) {
        return repositorioTecnologiaPort.findById(id)
                .switchIfEmpty(Mono.error(new NotFoundException("Tecnología no encontrada")));
    }
}


