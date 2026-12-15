package com.example.bipbippapelBackend.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name="pedido")
public class PedidosModel {
    //Atributos

    @Id //Llave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) //auto incremento
    private Long id_pedido;

    @ManyToOne
    @JoinColumn(name="id_usuario", nullable=false)
    private UsuarioModel usuario;

    @Column(nullable = false, length = 45,name="metodo_pago")
    private String metodoPago;

    @Column(nullable = false, length = 150,name="direccion")
    private String direccion;

    @Column(nullable = false, precision = 12, scale = 2,name="total")
    private BigDecimal total;

    @Column(name = "fecha_pedido", nullable = false, updatable = false)
    private LocalDate fechaPedido;

    @PrePersist  //runs a method right before a new entity is saved to the database for the first time.
    protected void onCreate() {
        //protected access modifier: accessible within the same package and by subclasses
        //In onCreate(), the activity is initialized.
        this.fechaPedido = LocalDate.now();
    }

    //Constructor vacío que JPA requiere
    public PedidosModel() {
    }

    //Constructor

    public PedidosModel(Long id_pedido, UsuarioModel usuario, String metodoPago, String direccion, BigDecimal total, LocalDate fechaPedido) {
        this.id_pedido = id_pedido;
        this.usuario = usuario;
        this.metodoPago = metodoPago;
        this.direccion = direccion;
        this.total = total;
        this.fechaPedido = fechaPedido;
    }

    //Getters - Setters


    public Long getId_pedido() {
        return id_pedido;
    }

    public void setId_pedido(Long id_pedido) {
        this.id_pedido = id_pedido;
    }

    public UsuarioModel getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioModel usuario) {
        this.usuario = usuario;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
    //fechaPedido sólo tiene el get, no se modifica

    public LocalDate getFechaPedido() {
        return fechaPedido;
    }
}
