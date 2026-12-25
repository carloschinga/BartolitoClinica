package com.bartolito.clinica.util.dto.petitorio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PetitorioSolicitudMovimientoRequest {
    private Integer movimiento_id;
    private String proceso_id;
    private Integer solicitud_id;
    private Integer codpro;
    private String codalm_origen;
    private String codalm_destino;
    private Integer cantidad;
    private String fecha;
    private String usuario;
    private Boolean estado;
}
