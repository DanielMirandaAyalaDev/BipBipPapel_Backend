package com.example.bipbippapelBackend.repository;

import com.example.bipbippapelBackend.model.categoriaModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface categoriaRepository extends JpaRepository<categoriaModel, Long> {
    List<categoriaModel> findByNombreCategoriaContainingIgnoreCase(String nombreCategoria);
}
