package com.example.bipbippapelBackend.model;

import jakarta.persistence.*;

@Entity
@Table(name ="categoria")
public class CategoriaModel {
    //Id por categoria creacion de atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Autoincrement SQL
    private Long id_categoria;
    @Column(nullable = false,length =50,name="nombre_categoria")
    private String nombreCategoria;
    @Column(nullable = false,length = 150, name="descripcion_categoria")
    private String descripcionCategoria;

    //Contructor JPAHibernate
    public CategoriaModel(){
    }

    //Constructor de la clase


    public CategoriaModel(Long id_categoria, String nombreCategoria, String descripcionCategoria) {
        this.id_categoria = id_categoria;
        this.nombreCategoria = nombreCategoria;
        this.descripcionCategoria = descripcionCategoria;
    }

    //Getters y setters de categoria
    public Long getId_categoria() {
        return id_categoria;
    }

    public void setId_categoria(Long id_categoria) {
        this.id_categoria = id_categoria;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }

    public String getDescripcionCategoria() {
        return descripcionCategoria;
    }

    public void setDescripcionCategoria(String descripcionCategoria) {
        this.descripcionCategoria = descripcionCategoria;
    }
}
