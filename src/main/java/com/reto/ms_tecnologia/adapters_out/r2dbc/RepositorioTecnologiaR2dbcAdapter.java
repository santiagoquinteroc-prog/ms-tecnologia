package com.reto.ms_tecnologia.adapters_out.r2dbc;

import com.reto.ms_tecnologia.adapters_out.r2dbc.mapper.TecnologiaPersistenceMapper;
import com.reto.ms_tecnologia.adapters_out.r2dbc.repository.TecnologiaR2dbcRepository;
import com.reto.ms_tecnologia.application.ports.out.RepositorioTecnologiaPort;
import com.reto.ms_tecnologia.domain.model.Tecnologia;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class RepositorioTecnologiaR2dbcAdapter implements RepositorioTecnologiaPort {

    private final TecnologiaR2dbcRepository tecnologiaR2dbcRepository;

    @Override
    public Mono<Tecnologia> save(Tecnologia tecnologia) {
        return tecnologiaR2dbcRepository.save(TecnologiaPersistenceMapper.toEntity(tecnologia))
                .map(TecnologiaPersistenceMapper::toDomain);
    }

    @Override
    public Mono<Tecnologia> findById(Long id) {
        return tecnologiaR2dbcRepository.findById(id)
                .map(TecnologiaPersistenceMapper::toDomain);
    }

    @Override
    public Flux<Tecnologia> findAll() {
        return tecnologiaR2dbcRepository.findAll()
                .map(TecnologiaPersistenceMapper::toDomain);
    }

    @Override
    public Mono<Boolean> existsByNombre(String nombre) {
        return tecnologiaR2dbcRepository.existsByNombre(nombre);
    }
}


