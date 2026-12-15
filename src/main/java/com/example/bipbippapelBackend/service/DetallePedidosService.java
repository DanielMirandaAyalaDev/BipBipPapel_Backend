package com.example.bipbippapelBackend.service;


import com.example.bipbippapelBackend.model.DetallePedidosModel;
import com.example.bipbippapelBackend.repository.DetallePedidosRepository;
import com.example.bipbippapelBackend.repository.PedidosRepository;
import com.example.bipbippapelBackend.repository.ProductosRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetallePedidosService {
    //ATRIBUTOS:
    private final DetallePedidosRepository repository;
    private final ProductosRepository productosRepository;
    private final PedidosRepository pedidosRepository;

    //CONSTRUCTOR:
    @Autowired //la anotación que permite inyectar unas dependencias con otras dentro de Spring .
    public DetallePedidosService(DetallePedidosRepository repository, ProductosRepository productosRepository, PedidosRepository pedidosRepository) {
        this.repository = repository;
        this.productosRepository = productosRepository;
        this.pedidosRepository = pedidosRepository;
    }


    //Delegamos TODAS las operaciones del Repository
    public List<DetallePedidosModel> findAll(){
        return this.repository.findAll();
    }

    public DetallePedidosModel findById(Long id_detalle_pedido){
        return repository.findById(id_detalle_pedido).orElse(null);
    }

    public DetallePedidosModel save(DetallePedidosModel d){
        return this.repository.save(d);
    }

    @Transactional //hace que un método o clase se ejecute dentro de una transacción de base de datos
    public DetallePedidosModel update(Long id_detalle_pedido, DetallePedidosModel actualizado){
        DetallePedidosModel d = findById(id_detalle_pedido);
        if (d==null){
            return null;
        }
        d.setCantidad(actualizado.getCantidad());
        d.setPrecioUnitario(actualizado.getPrecioUnitario());

        //nuevo: actualiza producto y pedido asociados
        d.setProducto(actualizado.getProducto());
        d.setPedido(actualizado.getPedido());

        return repository.save(d);
    }

    @Transactional
    public boolean delete (Long id_detalle_pedido){
        if(!repository.existsById(id_detalle_pedido)){
            return false;
        }
        repository.deleteById(id_detalle_pedido);
        return true;
    }
}
