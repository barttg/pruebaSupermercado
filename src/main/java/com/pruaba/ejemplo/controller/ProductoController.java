package com.pruaba.ejemplo.controller;

import com.pruaba.ejemplo.dto.ProductoDto;
import com.pruaba.ejemplo.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService prodService;

    @GetMapping()
    public ResponseEntity<List<ProductoDto>> productos(){
        return ResponseEntity.ok(prodService.getProduct());
    }


    @GetMapping("/{id}")
    public ResponseEntity<ProductoDto> product(@PathVariable Long id){
        return ResponseEntity.ok(prodService.findProd(id));
    }


    @PostMapping()
    public ResponseEntity<String> crearDto(@RequestBody ProductoDto product){
        prodService.crearProducto(product);
        return ResponseEntity.created(URI.create("/api/productos" + product.getId())).body("exitoso!!");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> actualizarProducto(@PathVariable Long id, @RequestBody ProductoDto dto) {
        // Primero ejecutar la lógica de negocio
        prodService.editProd(id, dto);
        return ResponseEntity.ok("Producto actualizado exitosamente");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarP(@PathVariable Long id){
        prodService.eliminarProd(id);
        return ResponseEntity.noContent().build();
    }

}
