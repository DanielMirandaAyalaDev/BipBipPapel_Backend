package com.example.bipbippapelBackend.controller;

import com.example.bipbippapelBackend.model.CategoriaModel;
import com.example.bipbippapelBackend.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bipbippapel/v1/findAllCategorias")
public class CategoriaController {

    //Inyeccion de CategiraService para usar los Controladores
private final CategoriaService serviceCategoria;


//Constructor para usar el Service
    @Autowired
    public CategoriaController(CategoriaService serviceCategoria) {
        this.serviceCategoria = serviceCategoria;
    }

    @GetMapping //Asocian un metodo de tipo GET
    public List<CategoriaModel> findAll() {
        return serviceCategoria.findAll();
    }

    //GET: Obtenemos por Categoria por ID
    @GetMapping("/{id}")
    public CategoriaModel findById(@PathVariable Long id) {
        return serviceCategoria.findById(id);
    }

    //Metedo para guardar la información en categoria
    @PostMapping
    public CategoriaModel create(@RequestBody CategoriaModel p) {
        return serviceCategoria.save(p);
    }

    //Metodo para actualizar una categoria
    @PutMapping("/{id}")
    public CategoriaModel update(@PathVariable Long id, @RequestBody CategoriaModel p) {
        return serviceCategoria.update(id, p);
    }

    //Metodo para eliminar un producto
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        boolean borrado = serviceCategoria.delete(id);
        return borrado ? "Categoria borrado con exito" : "La categoria a borrar no se encontró";
    }

    //Metodo para buscar producto por nombre
    @GetMapping("search")
    public List<CategoriaModel> search(@RequestParam String nombreCategoria) {
        return serviceCategoria.search(nombreCategoria);
    }
}
