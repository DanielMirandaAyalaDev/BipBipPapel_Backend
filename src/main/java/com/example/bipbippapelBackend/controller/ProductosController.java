package com.example.bipbippapelBackend.controller;

import com.example.bipbippapelBackend.model.ProductosModel;
import com.example.bipbippapelBackend.service.ProductosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //Indica que esta clase funcionará como un controlador REST: recibe y entiende peticiones
@RequestMapping("/bipbippapel/v1/findAllProductos") //Peticiones de tipo http: establece rutas (endpoints)
public class ProductosController {

    private final ProductosService service;

    //inyeccion de dependencias
    @Autowired
    public ProductosController(ProductosService service) {
        this.service = service;
    }


    @GetMapping //Asocian un metodo de tipo GET
    public List<ProductosModel> findAll() {
        return service.findAll();
    }

    //GET: Obtenemos por ID
    @GetMapping("/{id}")
    public ProductosModel findById(@PathVariable Long id) {
        return service.findById(id);
    }

    //Metedo para guardar la información
    @PostMapping
    public ProductosModel save(@RequestBody ProductosModel p) {
        return service.save(p);
    }

    //Metodo para actualizar un producto
    @PutMapping("/{id}")
    public ProductosModel update(@PathVariable Long id, @RequestBody ProductosModel p) {
        return service.update(id, p);
    }

    //Metodo para eliminar un producto
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        boolean borrado = service.delete(id);
        return borrado ? "Producto borrado con exito" : "EL producto a borrar no se encontró";
    }

    //Metodo para buscar producto por nombre
    @GetMapping("search")
    public List<ProductosModel> search(@RequestParam String nombreProducto) {
        return service.search(nombreProducto);
    }
}
