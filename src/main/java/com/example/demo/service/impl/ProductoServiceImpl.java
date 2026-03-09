
package com.example.demo.service.impl;

import com.example.demo.dto.ProductoRequestDTO;
import com.example.demo.dto.ProductoResponseDTO;
import com.example.demo.entity.Producto;
import com.example.demo.repository.ProductoRepository;
import com.example.demo.service.ProductoService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@Transactional
public class ProductoServiceImpl implements ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    private Producto convertToEntity(ProductoRequestDTO dto){
        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setCantidadStock(dto.getCantidadStock());
        producto.setActivo(dto.getActivo());
        return  producto;
    }

    private ProductoResponseDTO convertToResponseDTO(Producto producto){
        return ProductoResponseDTO.fromEntity(producto);
    }

    @Override
    public ProductoResponseDTO crearProducto(ProductoRequestDTO productoDTO){
        if(productoDTO.getNombre() == null || productoDTO.getNombre().trim().isEmpty()){
            throw new IllegalArgumentException("El nombre del produto es obligatorio");
        }

        if(productoDTO.getPrecio() == null || productoDTO.getPrecio().compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Se requiere un precio diferente de 0.");
        }

        if(productoDTO.getCantidadStock() == null || productoDTO.getCantidadStock() < 0 ){
            productoDTO.setPrecio(BigDecimal.valueOf(0));
        }

        if(productoDTO.getActivo() == null){
            productoDTO.setActivo(true);
        }

        Producto producto = convertToEntity(productoDTO);
        Producto nuevoProducto = productoRepository.save(producto);

        return convertToResponseDTO(nuevoProducto);
    }
}
