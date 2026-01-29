package com.reto.ms_tecnologia.application.ports.out;

import com.reto.ms_tecnologia.domain.model.Tecnologia;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface RepositorioTecnologiaPort {

    Mono<Tecnologia> save(Tecnologia tecnologia);

    Mono<Tecnologia> findById(Long id);

    Flux<Tecnologia> findAll();

    Mono<Boolean> existsByNombre(String nombre);
}


