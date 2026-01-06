package com.pruaba.ejemplo.service;

import com.pruaba.ejemplo.dto.DetalleVentaDto;
import com.pruaba.ejemplo.dto.VentaDto;
import com.pruaba.ejemplo.exception.NotFoundException;
import com.pruaba.ejemplo.mapper.Mapper;
import com.pruaba.ejemplo.model.DetalleVenta;
import com.pruaba.ejemplo.model.Producto;
import com.pruaba.ejemplo.model.Sucursal;
import com.pruaba.ejemplo.model.Venta;
import com.pruaba.ejemplo.repository.IProductoRepository;
import com.pruaba.ejemplo.repository.ISucursalRepository;
import com.pruaba.ejemplo.repository.IVentaRepository;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VentaService implements IVentaService{

    private final IVentaRepository ventaRepo;
    private final ISucursalRepository sucRepo;
    private final IProductoRepository prodRepo;

    @Override
    public List<VentaDto> getVentas() {

        List<Venta> ventas = ventaRepo.findAll();
        List<VentaDto> ventasDto =  new ArrayList<>();
        VentaDto dto;

        for (Venta v : ventas){
             dto = Mapper.toDto(v);
            ventasDto.add(dto);
        }

        return ventasDto;
    }

    @Override
    public void saveVenta(VentaDto request) {

        if (request == null) throw  new RuntimeException("ventaDto no puede ser null");
        if(request.getIdSucursal() == null) throw  new RuntimeException("tambien se debe incluir una sucursar");
        if(request.getDetalle() ==  null || request.getDetalle().isEmpty())
            throw  new RuntimeException("Se debe de incluir al menos un producto");

        //Buscar la sucursal
        Sucursal suc = sucRepo.findById(request.getIdSucursal()).orElse(null);
        if(suc == null){
            throw new NotFoundException("Sucursal no encontrada");
        }

        //Crear la venta
        Venta vent =  new Venta();

        vent.setFecha(request.getFecha());
        vent.setEstado(request.getEstado());
        vent.setTotal(request.getTotal());
        vent.setSucursal(suc);

        List<DetalleVenta> detalles = new ArrayList<>();

        Double totalCalculado = 0.0;
        for(DetalleVentaDto dtDto : request.getDetalle()){
            Producto p = prodRepo.findByNombre(dtDto.getNombreProd()).orElse(null);
            if (p == null){
                throw  new RuntimeException("producto no encontrado: " + dtDto.getNombreProd());
            }
            //Crear detalle
            DetalleVenta detalleVent = new DetalleVenta();
            detalleVent.setProducto(p);
            detalleVent.setPrecio(dtDto.getPrecio());
            detalleVent.setCantProd(dtDto.getCantProd());
            detalleVent.setVenta(vent);


            detalles.add(detalleVent);
            totalCalculado = totalCalculado+(dtDto.getPrecio() * dtDto.getCantProd());
        }
        vent.setDetalle(detalles);

        //Guardamos en la base de datos la venta
        ventaRepo.save(vent);
    }

    @Override
    public VentaDto fibdVenta(Long id) {
        Venta venta = ventaRepo.findById(id).orElseThrow(()-> new NotFoundException("Venta no encontrada"));
        return Mapper.toDto(venta);
    }

    @Override
    public void eliminarVent(Long id) {
        Venta v = ventaRepo.findById(id).orElse(null);
        if(v == null) throw new RuntimeException("Venta no encontrada");
        ventaRepo.deleteById(id);
        ventaRepo.delete(v);
    }

    @Override
    public void editVenta(Long id, VentaDto request) {

        Venta v = ventaRepo.findById(id).orElse(null);
        if(v == null) throw new RuntimeException("Venta no encontrada");
        if(request.getFecha() != null){
            v.setFecha(request.getFecha());
        }
        if(request.getEstado() != null){
            v.setEstado(request.getEstado());
        }

        if(request.getTotal() != null){
            v.setTotal(request.getTotal());
        }

        if(request.getIdSucursal() != null){
            Sucursal suc = sucRepo.findById(request.getIdSucursal()).orElse(null);

            if(suc == null) throw new NotFoundException("Sucursal no encontrada");
            v.setSucursal(suc);
        }

        ventaRepo.save(v);
    }
}
