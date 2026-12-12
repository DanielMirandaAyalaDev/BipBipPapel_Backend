package com.example.bipbippapelBackend.repository;

import com.example.bipbippapelBackend.model.CategoriaModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoriaRepository extends JpaRepository<CategoriaModel, Long> {
    List<CategoriaModel> findByNombreCategoriaContainingIgnoreCase(String nombreCategoria);
}
