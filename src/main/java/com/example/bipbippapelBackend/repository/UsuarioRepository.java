package com.example.bipbippapelBackend.repository;

import com.example.bipbippapelBackend.model.UsuarioModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;

public interface UsuarioRepository extends JpaRepository<UsuarioModel, Long> {
    @Query("select u from UsuarioModel u where lower(trim(u.correo_usuario)) = lower(?1)")
    List<UsuarioModel> porCorreo(String correo);
}
