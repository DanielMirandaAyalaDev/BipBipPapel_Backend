package com.example.bipbippapelBackend.service;

import com.example.bipbippapelBackend.model.ProductosModel;
import com.example.bipbippapelBackend.repository.CategoriaRepository;
import com.example.bipbippapelBackend.repository.ProductosRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProductosService {

    //Se crean atributos de las clases repositorio
    private ProductosRepository repository;
    private CategoriaRepository categoriaRepositorio;

    //Constructor
    @Autowired
    public ProductosService(ProductosRepository repositoru, CategoriaRepository categoriaRepository) {
        this.repository = repositoru;
        this.categoriaRepositorio = categoriaRepository;
    }

//Realizamos todas las funciones del repository

    //Metodo para enlisar todos los productos
    public List<ProductosModel> findAll() {
        return this.repository.findAll();
    }

    //Metodo para enlistar un producto
    public ProductosModel findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    //Metodo para guardar los productos
    public ProductosModel save(ProductosModel p) {
        return this.repository.save(p);
    }

    //Metodo para actualizar los productos
    @Transactional
    public ProductosModel update(Long id, ProductosModel actualizar) {
        ProductosModel p = findById(id);
        if (p == null) {
            return null;
        }
        p.setCategoria(actualizar.getCategoria());
        p.setNombreProducto(actualizar.getNombreProducto());
        p.setDescripcion_producto(actualizar.getDescripcion_producto());
        p.setPrecio(actualizar.getPrecio());
        p.setStock(actualizar.getStock());
        p.setImagen(actualizar.getImagen());
        p.setTexto_personalizado(actualizar.getTexto_personalizado());
        p.setDiseno_personalizado(actualizar.getDiseno_personalizado());
        p.setColor_personalizado(actualizar.getColor_personalizado());
        p.setCosto_personalizacion(actualizar.getCosto_personalizacion());
        return repository.save(p);
    }
    //Metodo para eliminar por Id un producto
    @Transactional
    public boolean delete(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }

    //Metodo para buscar por nombre del producto
    public List<ProductosModel> search(String nombreProducto){
       return repository.findByNombreProductoContainingIgnoreCase(nombreProducto);
    }

}
