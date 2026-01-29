package com.reto.ms_tecnologia.adapters_out.r2dbc.repository;

import com.reto.ms_tecnologia.adapters_out.r2dbc.entity.TecnologiaEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;


public interface TecnologiaR2dbcRepository extends ReactiveCrudRepository<TecnologiaEntity, Long> {

    Mono<Boolean> existsByNombre(String nombre);
}


