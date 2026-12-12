package com.example.bipbippapelBackend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "mensajes_contacto")
public class MensajeContactoModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, name = "id_mensaje")
    private Long id_mensaje;

    // El campo numérico conserva el contrato JSON y escribe la clave foránea.

    @ManyToOne
    @JoinColumn(nullable = false,name = "id_usuario")
    private UsuarioModel usuario;

    @Column(nullable = false, name = "asunto")
    private String asunto;

    @Column(nullable = false,name = "mensaje", columnDefinition = "TEXT")
    private String mensaje;

    @Column(nullable = false,name = "fecha_mensaje")
    private Date fecha_mensaje;

    //Constructor de Hibernate
    public MensajeContactoModel() {
    }

    //constructor de clase

    public MensajeContactoModel(Long id_mensaje, UsuarioModel usuario, String asunto, String mensaje, Date fecha_mensaje) {
        this.id_mensaje = id_mensaje;
        this.usuario = usuario;
        this.asunto = asunto;
        this.mensaje = mensaje;
        this.fecha_mensaje = fecha_mensaje;
    }


    //Getters and setters

    public Long getId_mensaje() {
        return id_mensaje;
    }

    public void setId_mensaje(Long id_mensaje) {
        this.id_mensaje = id_mensaje;
    }


    public UsuarioModel getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioModel usuario) {
        this.usuario = usuario;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Date getFecha_mensaje() {
        return fecha_mensaje;
    }

    public void setFecha_mensaje(Date fecha_mensaje) {
        this.fecha_mensaje = fecha_mensaje;
    }
}
