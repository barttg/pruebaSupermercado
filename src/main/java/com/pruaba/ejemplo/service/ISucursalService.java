package com.pruaba.ejemplo.service;

import com.pruaba.ejemplo.dto.SucursalDto;

import java.util.List;

public interface ISucursalService {

    public List<SucursalDto> sucursalGet();

    public void crearSucursal(SucursalDto request);

    public SucursalDto findSucursal(Long id);

    public void eliiminarSuc(Long id);

    public void actualizarSucursal(Long id, SucursalDto request);


}
