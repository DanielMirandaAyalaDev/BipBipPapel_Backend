package com.example.bipbippapelBackend.model;

import jakarta.persistence.*;

@Entity
@Table(name ="categoria")
public class categoriaModel {
    //Id por categoria creacion de atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Autoincrement SQL
    private Long id_categoria;
    @Column(nullable = false,name="nombre_categoria")
    private String nombre_categoria;
    @Column(nullable = false,name="descripcion_categoria")
    private String descripcion_categoria;

    //Contructor JPAHibernate
    public categoriaModel (){
    }

    //Constructor de la clase
    public categoriaModel(Long id_categoria, String nombre_categoria, String descripcion_categoria) {
        this.id_categoria = id_categoria;
        this.nombre_categoria = nombre_categoria;
        this.descripcion_categoria = descripcion_categoria;
    }

    //Getters y setters de categoria
    public Long getId_categoria() {
        return id_categoria;
    }

    public void setId_categoria(Long id_categoria) {
        this.id_categoria = id_categoria;
    }

    public String getNombre_categoria() {
        return nombre_categoria;
    }

    public void setNombre_categoria(String nombre_categoria) {
        this.nombre_categoria = nombre_categoria;
    }

    public String getDescripcion_categoria() {
        return descripcion_categoria;
    }

    public void setDescripcion_categoria(String descripcion_categoria) {
        this.descripcion_categoria = descripcion_categoria;
    }
}
