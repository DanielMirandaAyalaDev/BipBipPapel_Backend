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
    @JoinColumn(name="id_pedido", nullable=false)
    private PedidosModel pedido;

    @ManyToOne
    @JoinColumn(name="id_producto", nullable=false)
    private ProductosModel producto;



    @Column (nullable = false,name="cantidad")
    private Integer cantidad;

    @Column(nullable = false, precision = 12, scale = 2,name="precio_unitario")
      //precision son dígitos totales, scale la cantidad de dígitos a la derecha del punto
    private BigDecimal precioUnitario;

    //Constructor vacío que JPA requiere
    public DetallePedidosModel() {
    }

    //Constructor
    public DetallePedidosModel(Long id_detalle_pedido, ProductosModel producto, PedidosModel pedido, Integer cantidad, BigDecimal precioUnitario) {
        this.id_detalle_pedido = id_detalle_pedido;
        this.producto = producto;
        this.pedido = pedido;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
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

    public PedidosModel getPedido() {
        return pedido;
    }

    public void setPedido(PedidosModel pedido) {
        this.pedido = pedido;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }
}
