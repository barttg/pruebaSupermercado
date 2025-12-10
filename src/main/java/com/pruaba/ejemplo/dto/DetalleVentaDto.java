package com.pruaba.ejemplo.dto;


import lombok.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DetalleVentaDto {
    private Long id;
    private String nombreProd;
    private Integer cantProd;
    private double precio;
    private double subTotal;
}
