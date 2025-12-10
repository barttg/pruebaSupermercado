package com.pruaba.ejemplo.service;


import com.pruaba.ejemplo.dto.VentaDto;

import java.util.List;

public interface IVentaService {

    public List<VentaDto> getVentas();

    public void saveVenta(VentaDto request);

    public VentaDto fibdVenta(Long id);

    public void eliminarVent(Long id);

    public void editVenta(Long id, VentaDto request);
}
