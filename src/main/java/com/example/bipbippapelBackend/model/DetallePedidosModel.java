package com.example.bipbippapelBackend.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity //Clase persistir mientras JPA la administre
@Table(name = "detalle_pedido")
public class DetallePedidosModel {
    //Atributos
    @Id //Clave primaria
    @GeneratedValue( strategy = GenerationType.IDENTITY) //MySQL AUTO INCREMENT
    private Long id_detalle_pedido;

    @ManyToOne
    @JoinColumn(name="id_producto", nullable=false)
    private ProductosModel producto;

    @ManyToOne
    @JoinColumn(name="id_pedido", nullable=false)
    private PedidosModel orders;

    @Column (nullable = false,name="cantidad")
    private int cantidad;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal precio_unitario;

    //Constructor vacío que JPA requiere
    public DetallePedidosModel() {
    }

    //Constructor

    public DetallePedidosModel(Long id_detalle_pedido, ProductosModel producto, PedidosModel orders, int cantidad, BigDecimal precio_unitario) {
        this.id_detalle_pedido = id_detalle_pedido;
        this.producto = producto;
        this.orders = orders;
        this.cantidad = cantidad;
        this.precio_unitario = precio_unitario;
    }


    //Getters - Setters

    public Long getId_detalle_pedido() {
        return id_detalle_pedido;
    }

    public void setId_detalle_pedido(Long id_detalle_pedido) {
        this.id_detalle_pedido = id_detalle_pedido;
    }

    public ProductosModel getProducto() {
        return producto;
    }

    public void setProducto(ProductosModel producto) {
        this.producto = producto;
    }

    public PedidosModel getOrders() {
        return orders;
    }

    public void setOrders(PedidosModel orders) {
        this.orders = orders;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecio_unitario() {
        return precio_unitario;
    }

    public void setPrecio_unitario(BigDecimal precio_unitario) {
        this.precio_unitario = precio_unitario;
    }
}
