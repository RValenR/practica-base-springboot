
package com.example.demo.service.impl;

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

    @Override
    public Producto crearProducto(Producto producto){
        if(producto.getNombre() == null || producto.getNombre().trim().isEmpty()){
            throw new IllegalArgumentException("El nombre del produto es obligatorio");
        }

        if(producto.getPrecio() == null || producto.getPrecio().compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Se requiere un precio diferente de 0.");
        }

        if(producto.getCantidadStock() == null || producto.getCantidadStock() < 0 ){
            producto.setPrecio(BigDecimal.valueOf(0));
        }

        if(producto.getActivo() == null){
            producto.setActivo(true);
        }

        return productoRepository.save(producto);
    }
}
