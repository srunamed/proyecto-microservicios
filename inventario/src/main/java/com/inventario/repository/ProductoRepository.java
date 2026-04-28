package com.inventario.repository;

import com.inventario.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Buscar por categoría
    List<Producto> findByCategoria(String categoria);

    // Buscar por nombre (contiene, ignore case)
    List<Producto> findByNombreContainingIgnoreCase(String nombre);

    // Productos con stock bajo
    @Query("SELECT p FROM Producto p WHERE p.stock <= :limite")
    List<Producto> findByStockBajo(@Param("limite") int limite);

    // Buscar por rango de precio
    List<Producto> findByPrecioBetween(Double min, Double max);
}
