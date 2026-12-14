package com.example.bipbippapelBackend.repository;

import com.example.bipbippapelBackend.model.DetallePedidosModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetallePedidosRepository extends JpaRepository <DetallePedidosModel,Long> {
    //solo dejamos los métodos por defecto; finadAll, findAllById, save, update, delete

}
