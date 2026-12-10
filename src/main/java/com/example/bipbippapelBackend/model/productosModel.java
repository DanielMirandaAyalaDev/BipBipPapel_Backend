package com.example.bipbippapelBackend.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
//declaramos la clse como una entity y el nombre en la base de datos
@Entity
@Table(name="productos")
public class productosModel {
    //Atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//Auto increment en SQL
    private Long id_producto;

    @ManyToOne
    @JoinColumn(name ="id_categoria")
    private categoriaModel categoria;

    @Column(nullable = false,length = 50)
    private String nombre_producto;
    @Column(nullable = false,length = 100)
    private String descripcion_producto;
    @Column(nullable = false,precision = 12, scale = 2)
    private BigDecimal precio;
    @Column(nullable = false)
    private int stock;
    @Column(nullable = false,length = 150)
    private String imagen;
    @Column(nullable = false,length = 100)
    private String texto_personalizado;
    @Column(nullable = false,length = 150)
    private String diseno_personalizado;
    @Column(nullable = false,length = 50)
    private String color_personalizado;
    @Column(nullable = false,precision = 12,scale=2)
    private BigDecimal costo_personalizacion;


    //Constructor JPAHibernate
    public productosModel(){

    }

    //Constructor de clase productos
    public productosModel(Long id_producto, categoriaModel categoria, String nombre_producto, String descripcion_producto, BigDecimal precio, int stock, String imagen, String texto_personalizado, String diseno_personalizado, String color_personalizado, BigDecimal costo_personalizacion) {
        this.id_producto = id_producto;
        this.categoria = categoria;
        this.nombre_producto = nombre_producto;
        this.descripcion_producto = descripcion_producto;
        this.precio = precio;
        this.stock = stock;
        this.imagen = imagen;
        this.texto_personalizado = texto_personalizado;
        this.diseno_personalizado = diseno_personalizado;
        this.color_personalizado = color_personalizado;
        this.costo_personalizacion = costo_personalizacion;
    }

    //Getters y setters productos

    public Long getId_producto() {
        return id_producto;
    }

    public void setId_producto(Long id_producto) {
        this.id_producto = id_producto;
    }

    public categoriaModel getCategoria() {
        return categoria;
    }

    public void setCategoria(categoriaModel categoria) {
        this.categoria = categoria;
    }

    public String getNombre_producto() {
        return nombre_producto;
    }

    public void setNombre_producto(String nombre_producto) {
        this.nombre_producto = nombre_producto;
    }

    public String getDescripcion_producto() {
        return descripcion_producto;
    }

    public void setDescripcion_producto(String descripcion_producto) {
        this.descripcion_producto = descripcion_producto;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public String getTexto_personalizado() {
        return texto_personalizado;
    }

    public void setTexto_personalizado(String texto_personalizado) {
        this.texto_personalizado = texto_personalizado;
    }

    public String getDiseno_personalizado() {
        return diseno_personalizado;
    }

    public void setDiseno_personalizado(String diseno_personalizado) {
        this.diseno_personalizado = diseno_personalizado;
    }

    public String getColor_personalizado() {
        return color_personalizado;
    }

    public void setColor_personalizado(String color_personalizado) {
        this.color_personalizado = color_personalizado;
    }

    public BigDecimal getCosto_personalizacion() {
        return costo_personalizacion;
    }

    public void setCosto_personalizacion(BigDecimal costo_personalizacion) {
        this.costo_personalizacion = costo_personalizacion;
    }
}
