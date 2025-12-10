package com.pruaba.ejemplo.service;


import com.pruaba.ejemplo.dto.ProductoDto;

import java.util.List;

public interface IProductoService {

    public List<ProductoDto> getProduct();

    public void crearProducto(ProductoDto request);

    public ProductoDto findProd(Long id);

    public void eliminarProd(Long id);

    public void editProd(Long id, ProductoDto request);
}
