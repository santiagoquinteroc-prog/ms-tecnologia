package com.reto.ms_tecnologia.application.usecase;

import com.reto.ms_tecnologia.application.ports.out.RepositorioTecnologiaPort;
import com.reto.ms_tecnologia.domain.model.Tecnologia;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.Comparator;

@Service
@RequiredArgsConstructor
public class ListTecnologiasUseCase {

    @SuppressWarnings("unused")
    private final RepositorioTecnologiaPort repositorioTecnologiaPort;

    public Flux<Tecnologia> execute(int page, int size, String sort, boolean asc) {
        Comparator<Tecnologia> comparator;
        if ("nombre".equalsIgnoreCase(sort)) {
            comparator = Comparator.comparing(Tecnologia::getNombre, String.CASE_INSENSITIVE_ORDER);
        } else {
            comparator = Comparator.comparing(Tecnologia::getId);
        }
        if (!asc) {
            comparator = comparator.reversed();
        }
        long skip = (long) page * size;
        return repositorioTecnologiaPort.findAll()
                .sort(comparator)
                .skip(skip)
                .take(size);
    }
}


