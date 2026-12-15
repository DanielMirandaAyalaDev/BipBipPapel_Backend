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
    private Long idPedido;

    @ManyToOne
    @JoinColumn(name="id_isuario", nullable=false)
    private UsuarioModel idUsuario;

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

    public PedidosModel(Long idPedido, UsuarioModel idUsuario, String metodoPago, String direccion, BigDecimal total, LocalDate fechaPedido) {
        this.idPedido = idPedido;
        this.idUsuario = idUsuario;
        this.metodoPago = metodoPago;
        this.direccion = direccion;
        this.total = total;
        this.fechaPedido = fechaPedido;
    }

    //Getters - Setters


    public Long getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Long idPedido) {
        this.idPedido = idPedido;
    }

    public UsuarioModel getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(UsuarioModel idUsuario) {
        this.idUsuario = idUsuario;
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
