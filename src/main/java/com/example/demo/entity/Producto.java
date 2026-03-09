package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table (name="productos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column (nullable = false, length = 200)
    private String nombre;

    @Column (length = 1000)
    private String descripcion;

    @Column (nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column (name = "cantidad_stock")
    private Integer cantidadStock;

    @Column (name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Column (name = "activo")
    private Boolean activo = true;


    @PrePersist
    protected void onCreate(){
        fechaCreacion = LocalDateTime.now();
    }

}
