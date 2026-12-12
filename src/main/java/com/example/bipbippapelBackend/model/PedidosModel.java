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

    //tal vez faltan anotaciones para validaciones con numeros negativos
    
    @Column(nullable = false, length = 45,name="metodo_pago")
    private String metodo_pago;

    @Column(nullable = false, length = 150,name="direccion")
    private String direccion;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal total;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDate fecha_pedido;

    @PrePersist
    protected void onCreate() {
        this.fecha_pedido = LocalDate.now();
    }

    //Constructor vacío que JPA requiere
    public PedidosModel() {
    }

    //Constructor

    public PedidosModel(Long id_pedido, UsuarioModel usuario, String metodo_pago, String direccion, BigDecimal total, LocalDate fecha_pedido) {
        this.id_pedido = id_pedido;
        this.usuario = usuario;
        this.metodo_pago = metodo_pago;
        this.direccion = direccion;
        this.total = total;
        this.fecha_pedido = fecha_pedido;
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

    public String getMetodo_pago() {
        return metodo_pago;
    }

    public void setMetodo_pago(String metodo_pago) {
        this.metodo_pago = metodo_pago;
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

    public LocalDate getFecha_pedido() {
        return fecha_pedido;
    }
}
