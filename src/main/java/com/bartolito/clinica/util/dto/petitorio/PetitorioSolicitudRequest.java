package com.bartolito.clinica.util.dto.petitorio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PetitorioSolicitudRequest {
    private Integer solicitud_id;
    private Integer codpro;
    private String fecha;
    private Integer cantidad;
    private Boolean almacen;
    private Boolean proveedor;
    private Boolean estado;
    private String usuario;

    private String fechaInicio;
    private String fechaFin;

}
