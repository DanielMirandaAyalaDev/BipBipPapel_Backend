package com.example.bipbippapelBackend.repository;

import com.example.bipbippapelBackend.model.UsuarioModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<UsuarioModel, Long> {
}
