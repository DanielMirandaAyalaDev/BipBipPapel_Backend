package com.example.bipbippapelBackend.service;

import com.example.bipbippapelBackend.model.CategoriaModel;
import com.example.bipbippapelBackend.repository.CategoriaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {
    //Inyeccion de dependencias Categoria repositorio
    private final CategoriaRepository repositorioCategoria;

    @Autowired
    public CategoriaService(CategoriaRepository repository) {
        this.repositorioCategoria = repository;
    }

    //Delegamos todas las operaciones del repositorio
    public List<CategoriaModel> findAll() {
        return this.repositorioCategoria.findAll();
    }
    //Se crea metodo para buscar por Cateria por ID
    public CategoriaModel findById(Long id) {
        return repositorioCategoria.findById(id).orElse(null);
    }

    //Metodo para guardar las categorias
    public CategoriaModel save(CategoriaModel c) {
        return this.repositorioCategoria.save(c);
    }

    //Metodo para actualizar por id y categoria completa
    @Transactional
    public CategoriaModel update(Long id, CategoriaModel actualizado) {
        CategoriaModel c = findById(id);
        if (c == null) {
            return null;
        }
        c.setNombreCategoria(actualizado.getNombreCategoria());
        c.setDescripcionCategoria((actualizado.getDescripcionCategoria()));
        return repositorioCategoria.save(c);
    }

    //Metodo para eliminar Categoria
    @Transactional
    public boolean delete(Long id) {
        if (!repositorioCategoria.existsById(id)) {
            return false;
        }
        repositorioCategoria.deleteById(id);
        return true;
    }

    //metodo para Categoria por nombre
    public List<CategoriaModel> search(String nombreCategoria) {
        return repositorioCategoria.findByNombreCategoriaContainingIgnoreCase(nombreCategoria);
    }


}
