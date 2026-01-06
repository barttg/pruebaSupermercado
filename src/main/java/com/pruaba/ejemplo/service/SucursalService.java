package com.pruaba.ejemplo.service;

import com.pruaba.ejemplo.dto.SucursalDto;
import com.pruaba.ejemplo.exception.NotFoundException;
import com.pruaba.ejemplo.mapper.Mapper;
import com.pruaba.ejemplo.model.Sucursal;
import com.pruaba.ejemplo.repository.ISucursalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.channels.NonReadableChannelException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SucursalService implements  ISucursalService{

    private final ISucursalRepository repo;

    @Override
    public List<SucursalDto> sucursalGet() {
        return repo.findAll()
                .stream()
                .map(Mapper::toDto)
                .toList();
    }

    @Override
    public void crearSucursal(SucursalDto request) {

        Sucursal sucursal = Sucursal.builder()
                .nombre(request.getNombre())
                .direccion(request.getDireccion())
                .build();
        repo.save(sucursal);

    }

    @Override
    public SucursalDto findSucursal(Long id) {
        Sucursal suc = repo.findById(id).orElseThrow(()-> new NotFoundException("Sucursal no encontrada"));
        return Mapper.toDto(suc);
    }

    @Override
    public void eliiminarSuc(Long id) {
        if(!repo.existsById(id)) {
            throw new NotFoundException("La sucursal a eliminar no a sido encontrada");
        }

    }

    @Override
    public void actualizarSucursal(Long id, SucursalDto request) {
        Sucursal sucursal = repo.findById(id).orElseThrow(()-> new NotFoundException("Sucursal no encontrada"));
        sucursal.setDireccion(request.getDireccion());
        sucursal.setNombre(request.getNombre());
    }
}
