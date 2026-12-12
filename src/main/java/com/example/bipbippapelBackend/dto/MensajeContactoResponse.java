package com.example.bipbippapelBackend.dto;

import com.example.bipbippapelBackend.model.MensajeContactoModel;
import java.util.Date;

public class MensajeContactoResponse {
   private final Long id_mensaje;
   private final Long id_usuario;
   private final String asunto;
   private final String mensaje;
   private final Date fecha_mensaje;

   public MensajeContactoResponse(MensajeContactoModel datos) {
      this.id_mensaje = datos.getId_mensaje();
      this.id_usuario = datos.getUsuario().getId_usuario();
      this.asunto = datos.getAsunto();
      this.mensaje = datos.getMensaje();
      this.fecha_mensaje = datos.getFecha_mensaje();
   }

   public Long getId_mensaje() {
      return this.id_mensaje;
   }

   public Long getId_usuario() {
      return this.id_usuario;
   }

   public String getAsunto() {
      return this.asunto;
   }

   public String getMensaje() {
      return this.mensaje;
   }

   public Date getFecha_mensaje() {
      return this.fecha_mensaje;
   }
}
