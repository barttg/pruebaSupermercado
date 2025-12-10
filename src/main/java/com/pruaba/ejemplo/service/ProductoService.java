package com.pruaba.ejemplo.service;

import com.pruaba.ejemplo.dto.ProductoDto;
import com.pruaba.ejemplo.exception.NotFoundException;
import com.pruaba.ejemplo.mapper.Mapper;
import com.pruaba.ejemplo.model.Producto;
import com.pruaba.ejemplo.repository.IProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoService implements IProductoService{

    private final IProductoRepository prodRepo;


    @Override
    public List<ProductoDto> getProduct() {
        return prodRepo.findAll().stream().map(Mapper::toDto).toList();
    }

    @Override
    public void crearProducto(ProductoDto request) {
        var prod = Producto.builder()
                .nombre(request.getNombre())
                .categoria(request.getCategoria())
                .precio(request.getPrecio())
                .cantidad(request.getCantidad())
                .build();
         Mapper.toDto(prodRepo.save(prod));
    }

    @Override
    public ProductoDto findProd(Long id) {

        Producto prod =  prodRepo.findById(id)
                .orElseThrow(()-> new NotFoundException("Producto no encontrado"));


        return Mapper.toDto(prod);
    }

    @Override
    public void eliminarProd(Long id) {

        if(!prodRepo.existsById(id)){
            throw new NotFoundException("Producto a eliminar no encontrado");
        }


          prodRepo.deleteById(id);
    }

    @Override
    public void editProd(Long id, ProductoDto request) {

        Producto produ = prodRepo.findById(id).orElseThrow(()-> new NotFoundException("Producto no encontrado"));

        produ.setNombre(request.getNombre());
        produ.setCategoria(request.getCategoria());
        produ.setCantidad(request.getCantidad());
        produ.setPrecio(request.getPrecio());


        Mapper.toDto(prodRepo.save(produ));
    }
}
