package com.reto.ms_tecnologia.adapters_in.web.mapper;

import com.reto.ms_tecnologia.adapters_in.web.dto.TecnologiaCreateRequest;
import com.reto.ms_tecnologia.adapters_in.web.dto.TecnologiaResponse;
import com.reto.ms_tecnologia.domain.model.Tecnologia;

public final class TecnologiaWebMapper {

    private TecnologiaWebMapper() {
    }

    public static Tecnologia toDomain(TecnologiaCreateRequest request) {
        return new Tecnologia(null, request.getNombre(), request.getDescripcion());
    }

    public static TecnologiaResponse toResponse(Tecnologia tecnologia) {
        return new TecnologiaResponse(tecnologia.getId(), tecnologia.getNombre(), tecnologia.getDescripcion());
    }
}


