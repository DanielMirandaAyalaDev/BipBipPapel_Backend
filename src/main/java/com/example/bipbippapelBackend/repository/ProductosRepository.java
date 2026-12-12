package com.example.bipbippapelBackend.repository;

import com.example.bipbippapelBackend.model.productosModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface productosRepository extends JpaRepository<productosModel, Long> {
List<productosModel> findByNombreProductoContainingIgnoreCase(String nombreProducto);
}
