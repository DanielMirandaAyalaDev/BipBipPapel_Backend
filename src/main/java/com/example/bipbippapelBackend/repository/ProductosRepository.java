package com.example.bipbippapelBackend.repository;

import com.example.bipbippapelBackend.model.ProductosModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductosRepository extends JpaRepository<ProductosModel, Long> {
List<ProductosModel> findByNombreProductoContainingIgnoreCase(String nombreProducto);
}
