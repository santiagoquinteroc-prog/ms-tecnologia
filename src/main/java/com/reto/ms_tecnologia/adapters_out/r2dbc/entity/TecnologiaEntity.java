package com.reto.ms_tecnologia.adapters_out.r2dbc.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("tecnologias")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TecnologiaEntity {
    @Id
    private Long id;

    private String nombre;

    private String descripcion;
}


