package com.inventario.service;

import com.inventario.model.*;
import com.inventario.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<ProductoResponse> obtenerTodos() {
        return repository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public ProductoResponse obtenerPorId(Long id) {
        Producto p = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Producto no encontrado con ID: " + id));
        return toResponse(p);
    }

    @Transactional
    public ProductoResponse crear(ProductoRequest req) {
        Producto p = toEntity(req);
        return toResponse(repository.save(p));
    }

    @Transactional
    public ProductoResponse actualizar(Long id, ProductoRequest req) {
        Producto p = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Producto no encontrado con ID: " + id));
        p.setNombre(req.getNombre());
        p.setDescripcion(req.getDescripcion());
        p.setPrecio(req.getPrecio());
        p.setStock(req.getStock());
        p.setCategoria(req.getCategoria());
        return toResponse(repository.save(p));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Producto no encontrado con ID: " + id);
        }
        repository.deleteById(id);
    }

    public List<ProductoResponse> porCategoria(String categoria) {
        return repository.findByCategoria(categoria).stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<ProductoResponse> buscarPorNombre(String nombre) {
        return repository.findByNombreContainingIgnoreCase(nombre).stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<ProductoResponse> stockBajo(int limite) {
        return repository.findByStockBajo(limite).stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional
    public ProductoResponse actualizarStock(Long id, int cantidad) {
        Producto p = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Producto no encontrado con ID: " + id));
        int nuevoStock = p.getStock() + cantidad;
        if (nuevoStock < 0) {
            throw new IllegalArgumentException("Stock insuficiente. Stock actual: " + p.getStock());
        }
        p.setStock(nuevoStock);
        return toResponse(repository.save(p));
    }

    private Producto toEntity(ProductoRequest req) {
        return Producto.builder()
                .nombre(req.getNombre())
                .descripcion(req.getDescripcion())
                .precio(req.getPrecio())
                .stock(req.getStock())
                .categoria(req.getCategoria())
                .build();
    }

    private ProductoResponse toResponse(Producto p) {
        ProductoResponse r = new ProductoResponse();
        r.setId(p.getId());
        r.setNombre(p.getNombre());
        r.setDescripcion(p.getDescripcion());
        r.setPrecio(p.getPrecio());
        r.setStock(p.getStock());
        r.setCategoria(p.getCategoria());
        r.setCreatedAt(p.getCreatedAt() != null ? p.getCreatedAt().toString() : null);
        r.setUpdatedAt(p.getUpdatedAt() != null ? p.getUpdatedAt().toString() : null);
        return r;
    }
}
