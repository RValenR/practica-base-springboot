package com.example.demo.repository;

import com.example.demo.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByNombre(String nombre);

    List<Producto> findByNombreContaining(String text);

    List<Producto> findByPrecioGreaterThan(BigDecimal precio);

    List<Producto> findByPrecioBetween(BigDecimal precioMin, BigDecimal precioMax);

    boolean existsByNombre (String nombre);

}
