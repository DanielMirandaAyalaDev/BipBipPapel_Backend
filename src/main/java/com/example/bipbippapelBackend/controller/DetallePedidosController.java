package com.example.bipbippapelBackend.controller;


import com.example.bipbippapelBackend.model.DetallePedidosModel;
import com.example.bipbippapelBackend.model.PedidosModel;
import com.example.bipbippapelBackend.service.DetallePedidosService;
import com.example.bipbippapelBackend.service.PedidosService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController //Indica que esta clase funcionará como un controlador REST: recibe y entiende peticiones
@RequestMapping("/bipbippapel/v1/findAllOrderDetails") //Peticiones de tipo http: establece rutas (endpoints)
public class DetallePedidosController {

    private final DetallePedidosService service;
    //Inyección de dependencias
    @Autowired //Sirve para trabajar con un ÚNICO constructor
    public DetallePedidosController(DetallePedidosService service) {
        this.service = service;
    }

    @GetMapping //Asocian un metodo de tipo GET
    //Get para convertir cada entidad de la lista en un dto
    public List<DetallePedidosModel> findAll(){
        return service.findAll();
    }

    //GET: Obtenemos por ID
    @GetMapping("/{id_detalle_pedido}")
    public DetallePedidosModel findById(@PathVariable Long id_detalle_pedido){
        return service.findById(id_detalle_pedido);
    }

    //POST: Crear un nuevo producto
    //se agrega anotacion @Valid
    /*• En controladores o métodos: Al poner @Valid antes de un parámetro (por ejemplo, junto a @RequestBody), el framework revisa los datos recibidos antes de procesarlos.
• En objetos anidados: Si colocas @Valid sobre un atributo que es otro objeto, también valida las reglas de esa clase interna.
• Si falla la validación: Se lanza una excepción (como MethodArgumentNotValidException) o se registran los errores (por ejemplo, en un BindingResult) en lugar de aceptar datos inválidos.*/
    @PostMapping //annotation for mapping HTTP POST requests onto specific handler methods.
    public  DetallePedidosModel create(@RequestBody DetallePedidosModel pm ){
        return service.save(pm);
        //@RequestBody  lee el cuerpo de una petición HTTP (normalmente en JSON o XML) y lo convierte
        //automáticamente en un objeto Java (como un DTO o modelo) para usarlo en un controlador.
    }

    //PUT: Actualizar un producto existente
    @PutMapping("/{id_detalle_pedido}")
    public DetallePedidosModel update(@PathVariable Long id_detalle_pedido, @RequestBody DetallePedidosModel pm){
        return service.update(id_detalle_pedido,pm);
    }

    //DELETE: Borrar productos
    @DeleteMapping("/{id_detalle_pedido}")
    public String delete (@PathVariable Long id_detalle_pedido){
        boolean borrado = service.delete(id_detalle_pedido);
        return borrado ? "Pedido con id: "+id_detalle_pedido+" se eliminó con éxito" : "No se encontró el pedido on id: " + id_detalle_pedido;
    }

}
