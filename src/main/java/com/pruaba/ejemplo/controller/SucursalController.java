package com.pruaba.ejemplo.controller;

import com.pruaba.ejemplo.dto.SucursalDto;
import com.pruaba.ejemplo.service.ISucursalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/sucursales")
public class SucursalController {

    private final ISucursalService sucRepo;

    @GetMapping()
    public ResponseEntity<List<SucursalDto>> traerSucursal(){
        return ResponseEntity.ok(sucRepo.sucursalGet());
    }

    @PostMapping
    public ResponseEntity<String> create(@RequestBody SucursalDto dto){
        sucRepo.crearSucursal(dto);
        return ResponseEntity.created(URI.create("/api/sucursales/" + dto.getId())).body("Exitoso");
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @RequestBody SucursalDto dto){
        sucRepo.actualizarSucursal(id, dto);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        sucRepo.eliiminarSuc(id);
        return ResponseEntity.noContent().build();
    }





}
