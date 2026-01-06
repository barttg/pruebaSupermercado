package com.pruaba.ejemplo.mapper;

import com.pruaba.ejemplo.dto.DetalleVentaDto;
import com.pruaba.ejemplo.dto.ProductoDto;
import com.pruaba.ejemplo.dto.SucursalDto;
import com.pruaba.ejemplo.dto.VentaDto;
import com.pruaba.ejemplo.model.DetalleVenta;
import com.pruaba.ejemplo.model.Producto;
import com.pruaba.ejemplo.model.Sucursal;
import com.pruaba.ejemplo.model.Venta;

import java.util.stream.Collectors;

public class Mapper {

    //Mapeo de producto a DTO
    public static ProductoDto toDto(Producto p) {
        if (p == null) return null;

        return ProductoDto.builder()
                .id(p.getId())
                .nombre(p.getNombre())
                .categoria(p.getCategoria())
                .precio(p.getPrecio())
                .cantidad(p.getCantidad())
                .build();
    }
    //Mapeo de Venta a DTO

    public static VentaDto toDto (Venta venta){
        if(venta == null) return null;

        var detalle = venta.getDetalle().stream().map(det ->
                DetalleVentaDto.builder()
                        .id(det.getProducto().getId())
                        .nombreProd(det.getProducto().getNombre())
                        .cantProd(det.getCantProd())
                        .precio(det.getPrecio())
                        .subTotal(det.getPrecio() * det.getCantProd())
                        .build()
        ).collect(Collectors.toList());

        var total = detalle.stream()
                .map(DetalleVentaDto::getSubTotal)
                .reduce(0.0, Double::sum);

        return VentaDto.builder()
                .id(venta.getId())
                .fecha(venta.getFecha())
                .idSucursal(venta.getSucursal().getId())
                .estado(venta.getEstado())
                .detalle(detalle)
                .total(total)
                .build();

    }
    //Mapeo de Sucursal  a DTO

    public static SucursalDto toDto(Sucursal s){
        if( s == null) return null;

        return SucursalDto.builder()
                .id(s.getId())
                .nombre(s.getNombre())
                .direccion(s.getDireccion())
                .build();

    }
}
