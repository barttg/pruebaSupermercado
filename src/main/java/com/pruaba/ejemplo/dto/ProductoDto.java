package com.pruaba.ejemplo.dto;

import lombok.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductoDto {
    private Long id;
    private String nombre;
    private String categoria;
    private double precio;
    private int cantidad;
}
