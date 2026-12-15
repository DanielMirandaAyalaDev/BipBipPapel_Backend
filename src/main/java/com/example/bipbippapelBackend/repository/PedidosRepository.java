package com.example.bipbippapelBackend.repository;

import com.example.bipbippapelBackend.model.PedidosModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface PedidosRepository extends JpaRepository<PedidosModel, Long> {
    List<PedidosModel> findByFechaPedido(LocalDate fechaPedido);
}
