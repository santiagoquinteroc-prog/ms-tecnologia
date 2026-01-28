package com.reto.ms_tecnologia.application.usecase;

import com.reto.ms_tecnologia.application.ports.out.RepositorioTecnologiaPort;
import com.reto.ms_tecnologia.domain.exception.DuplicateException;
import com.reto.ms_tecnologia.domain.model.Tecnologia;
import com.reto.ms_tecnologia.domain.rules.TecnologiaRules;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class CreateTecnologiaUseCase {

    @SuppressWarnings("unused")
    private final RepositorioTecnologiaPort repositorioTecnologiaPort;

    public Mono<Tecnologia> execute(Tecnologia tecnologia) {
        return TecnologiaRules.validarNombre(tecnologia.getNombre())
                .then(TecnologiaRules.validarDescripcion(tecnologia.getDescripcion()))
                .then(repositorioTecnologiaPort.existsByNombre(tecnologia.getNombre()))
                .flatMap(exists -> {
                    if (Boolean.TRUE.equals(exists)) {
                        return Mono.error(new DuplicateException("La tecnología ya existe"));
                    }
                    return repositorioTecnologiaPort.save(tecnologia);
                });
    }
}


