package com.example.bipbippapelBackend.controller;

import com.example.bipbippapelBackend.model.PedidosModel;
import com.example.bipbippapelBackend.service.PedidosService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController //Indica que esta clase funcionará como un controlador REST: recibe y entiende peticiones
@RequestMapping("/bipbippapel/v1/findAllOrders") //Peticiones de tipo http: establece rutas (endpoints)

public class PedidosController {

    private final PedidosService service;
    //Inyección de dependencias
    @Autowired //Sirve para trabajar con un ÚNICO constructor
    public PedidosController(PedidosService service){
        this.service=service;
    }

    @GetMapping //Asocian un metodo de tipo GET
    public List<PedidosModel> findAll(){
        return service.findAll();
    }

    //GET: Obtenemos por ID
    @GetMapping("/{id_pedido}")
    public PedidosModel findById(@PathVariable Long id_pedido){
        return service.findById(id_pedido);
    }

    //POST: Crear un nuevo producto
    //se agrega anotacion @Valid for method level validation. We also use it to mark a member attribute for validation.
    @PostMapping //nnotation for mapping HTTP POST requests onto specific handler methods.
    public  PedidosModel create(@Valid @RequestBody PedidosModel p ){
        return service.save(p);
        //@RequestBody  lee el cuerpo de una petición HTTP (normalmente en JSON o XML) y lo convierte
        //automáticamente en un objeto Java (como un DTO o modelo) para usarlo en un controlador.
    }
    //PUT: Actualizar un producto existente
    @PutMapping("/{id_pedido}")
    public PedidosModel update(@PathVariable Long id_pedido, @RequestBody PedidosModel p){
        return service.update(id_pedido,p);
    }

    //DELETE: Borrar productos
    @DeleteMapping("/{id_pedido}")
    public String delete (@PathVariable Long id_pedido){
        boolean borrado = service.delete(id_pedido);
        return borrado ? "Pedido con id: "+id_pedido+" se eliminó con éxito" : "No se encontró el pedido on id: " + id_pedido;
    }

    //Get: buscar productos por fecha
    @GetMapping("search")
    public List<PedidosModel> search(
            @RequestParam LocalDate fechaPedido){
        return service.search(fechaPedido);
        // @RequestParam: to bind Servlet request parameters (query parameters or form data)
        // to a method argument in a controller.
    }
}
