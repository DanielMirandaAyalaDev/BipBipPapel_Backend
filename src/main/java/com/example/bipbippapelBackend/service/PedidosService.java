package com.example.bipbippapelBackend.service;
import com.example.bipbippapelBackend.model.PedidosModel;
import com.example.bipbippapelBackend.repository.UsuarioRepository;
import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

//Se importa la interfaz
import com.example.bipbippapelBackend.repository.PedidosRepository;
//Service tiene la lógica del negocio
@Service
public class PedidosService {
    // Va a depender de Repository INYECTÁNDOLO

    //ATRIBUTOS:
    private final PedidosRepository repository;
    private final UsuarioRepository usuarioRepository;
    //final impide reasignar variables, sobrescribir métodos o heredar clase

    //CONSTRUCTOR:
    @Autowired //la anotación que permite inyectar unas dependencias con otras dentro de Spring .
    public PedidosService(PedidosRepository repository, UsuarioRepository usuarioRepository) {
        this.repository = repository;
        this.usuarioRepository = usuarioRepository;
    }




    //Delegamos TODAS las operaciones del Repository
    public List<PedidosModel> findAll(){
        return this.repository.findAll();
    }
    public PedidosModel findById(Long idPedido) {
        return repository.findById(idPedido).orElse(null);
    }

    public PedidosModel save (PedidosModel p){
        return this.repository.save(p);
    }

    @Transactional //hace que un método o clase se ejecute dentro de una transacción de base de datos
    public PedidosModel update(Long idPedido, PedidosModel actualizado){
        PedidosModel p = findById(idPedido);
        if (p==null)  {
            return null;
        }
        p.setDireccion(actualizado.getDireccion());
        p.setMetodoPago(actualizado.getMetodoPago());
        p.setTotal(actualizado.getTotal());

        //nuevo: actualiza usuario asociado
        p.setIdUsuario(actualizado.getIdUsuario());

        return repository.save(p);
    }

    @Transactional
    public boolean delete (Long idPedido){
        if (!repository.existsById(idPedido)){
            return false;
        }
        repository.deleteById(idPedido);
        return true;
    }

    public List<PedidosModel> search (LocalDate fechaPedido){

        return repository.findByFechaPedido(fechaPedido);
    }

}
