package com.reto.ms_tecnologia.adapters_out.r2dbc.mapper;

import com.reto.ms_tecnologia.adapters_out.r2dbc.entity.TecnologiaEntity;
import com.reto.ms_tecnologia.domain.model.Tecnologia;

public final class TecnologiaPersistenceMapper {

    private TecnologiaPersistenceMapper() {
    }

    public static TecnologiaEntity toEntity(Tecnologia tecnologia) {
        return new TecnologiaEntity(tecnologia.getId(), tecnologia.getNombre(), tecnologia.getDescripcion());
    }

    public static Tecnologia toDomain(TecnologiaEntity entity) {
        return new Tecnologia(entity.getId(), entity.getNombre(), entity.getDescripcion());
    }
}


