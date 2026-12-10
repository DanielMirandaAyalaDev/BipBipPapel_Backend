package com.example.bipbippapelBackend.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuarios")
public class usuarioModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long id_usuario;

    @Column(name = "nombre_completo_usuario")
    private String nombre_completo_usuario;

    @Column(name = "rol_usuario")
    private String rol_usuario;

    @Column(name = "correo_usuario")
    private String correo_usuario;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(nullable = false, name = "contrasenia")
    private String contrasenia;

    @Column(nullable = false, name = "telefono_usuario")
    private String telefono_usuario;

    //constructor Hibernate
    public usuarioModel() {
    }

    //contructor clase
    public usuarioModel(Long id_usuario, String nombre_completo_usuario, String rol_usuario, String correo_usuario, String contrasenia, String telefono_usuario) {
        this.id_usuario = id_usuario;
        this.nombre_completo_usuario = nombre_completo_usuario;
        this.rol_usuario = rol_usuario;
        this.correo_usuario = correo_usuario;
        this.contrasenia = contrasenia;
        this.telefono_usuario = telefono_usuario;
    }

    //Getters and Setters.


    public Long getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(Long id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getNombre_completo_usuario() {
        return nombre_completo_usuario;
    }

    public void setNombre_completo_usuario(String nombre_completo_usuario) {
        this.nombre_completo_usuario = nombre_completo_usuario;
    }

    public String getRol_usuario() {
        return rol_usuario;
    }

    public void setRol_usuario(String rol_usuario) {
        this.rol_usuario = rol_usuario;
    }

    public String getCorreo_usuario() {
        return correo_usuario;
    }

    public void setCorreo_usuario(String correo_usuario) {
        this.correo_usuario = correo_usuario;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public String getTelefono_usuario() {
        return telefono_usuario;
    }

    public void setTelefono_usuario(String telefono_usuario) {
        this.telefono_usuario = telefono_usuario;
    }

    @Override
    public String toString() {
        return "UsuarioModel[id_usuario=" + id_usuario + "]";
    }
}
