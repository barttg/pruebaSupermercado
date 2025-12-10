package com.pruaba.ejemplo.dto;

import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VentaDto {

    private Long id;
    private LocalDate fecha;
    private String estado;
    private Long idSucursal;

    private List<DetalleVentaDto> detalle;

    private Double total;
}
