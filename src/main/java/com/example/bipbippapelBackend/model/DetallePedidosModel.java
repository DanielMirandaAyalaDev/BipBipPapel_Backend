package com.example.bipbippapelBackend.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity //Clase persistir mientras JPA la administre
@Table(name = "detallePedido")
public class DetallePedidosModel {
    //Atributos
    @Id //Clave primaria
    @GeneratedValue( strategy = GenerationType.IDENTITY) //MySQL AUTO INCREMENT
    private Long idDetallePedido;

    @ManyToOne
    @JoinColumn(name="idProducto", nullable=false)
    private ProductosModel idProducto;

    @ManyToOne
    @JoinColumn(name="idPedido", nullable=false)
    private PedidosModel idPedido;

    @Column (nullable = false,name="cantidad")
    private int cantidad;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal precio_unitario;
    //precision son dígitos totales, scale la cantidad de dígitos a la derecha del punto
    private BigDecimal precioUnitario;

    //Constructor vacío que JPA requiere
    public DetallePedidosModel() {
    }

    //Constructor


    public DetallePedidosModel(Long idDetallePedido, ProductosModel idProducto, PedidosModel idPedido, int cantidad, BigDecimal precioUnitario) {
        this.idDetallePedido = idDetallePedido;
        this.idProducto = idProducto;
        this.idPedido = idPedido;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    //Getters - Setters

   public Long getIdDetallePedido() {
        return idDetallePedido;
    }

    public void setIdDetallePedido(Long idDetallePedido) {
        this.idDetallePedido = idDetallePedido;
    }

    public ProductosModel getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(ProductosModel idProducto) {
        this.idProducto = idProducto;
    }

    public PedidosModel getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(PedidosModel idPedido) {
        this.idPedido = idPedido;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }
}
