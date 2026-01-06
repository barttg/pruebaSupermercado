package com.pruaba.ejemplo.controller;

import com.pruaba.ejemplo.dto.SucursalDto;
import com.pruaba.ejemplo.dto.VentaDto;
import com.pruaba.ejemplo.service.IVentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/ventas")
public class VentaController {

    private final IVentaService ventService;

    @GetMapping
    public ResponseEntity<List<VentaDto>> ventas(){
        return ResponseEntity.ok(ventService.getVentas());
    }

    @PostMapping
    public ResponseEntity<String> create(@RequestBody VentaDto dto){
        ventService.saveVenta(dto);
        return ResponseEntity.created(URI.create("/api/ventas/" + dto.getId())).body("Exitosoo");
    }


    @PutMapping("/{id}")
    public ResponseEntity<Void> editar(@PathVariable Long id, @RequestBody VentaDto dto){
        ventService.editVenta(id, dto);
        return ResponseEntity.noContent().build();
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        ventService.eliminarVent(id);
        return ResponseEntity.noContent().build();
    }




}
