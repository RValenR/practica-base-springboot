package com.example.demo.service;

import com.example.demo.dto.ProductoRequestDTO;
import com.example.demo.dto.ProductoResponseDTO;

public interface ProductoService {
//    CRUD
    ProductoResponseDTO crearProducto(ProductoRequestDTO producto);

}

