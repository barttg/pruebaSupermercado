package com.pruaba.ejemplo.dto;

import lombok.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SucursalDto {

    private Long id;
    private String nombre;
    private String direccion;
}
