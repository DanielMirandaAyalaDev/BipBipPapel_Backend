package com.example.bipbippapelBackend.service;

import com.example.bipbippapelBackend.model.MensajeContactoModel;
import com.example.bipbippapelBackend.model.UsuarioModel;
import com.example.bipbippapelBackend.repository.MensajeContactoRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class MensajeContactoService {
   private final MensajeContactoRepository repository;
   private final UsuarioService usuarioService;

   public MensajeContactoService(MensajeContactoRepository repository, UsuarioService usuarioService) {
      this.repository = repository;
      this.usuarioService = usuarioService;
   }

   public List<MensajeContactoModel> listar() {
      return this.repository.findAll();
   }

   public MensajeContactoModel buscar(Long id_mensaje) {
      return this.repository.findById(id_mensaje).orElse(null);

   }

   public MensajeContactoModel crear(MensajeContactoModel datos) {
      UsuarioModel usuario = this.validarYBuscarUsuario(datos);
      if (usuario == null) {
         return null;
      } else {
         datos.setMensaje(datos.getMensaje());
         datos.setAsunto(datos.getAsunto());
         datos.setFecha_mensaje(datos.getFecha_mensaje());
         datos.setUsuario(usuario);
         return this.repository.save(datos);
      }
   }

   public MensajeContactoModel actualizar(Long id_mensaje, MensajeContactoModel datos) {
      MensajeContactoModel mensaje = this.buscar(id_mensaje);
      if (mensaje == null) {
         return null;
      } else {
         UsuarioModel usuario = this.validarYBuscarUsuario(datos);
         if (usuario == null) {
            return null;
         } else {
            mensaje.setUsuario(usuario);
            mensaje.setAsunto(datos.getAsunto());
            mensaje.setMensaje(datos.getMensaje());
            mensaje.setFecha_mensaje(datos.getFecha_mensaje());
            return this.repository.save(mensaje);
         }
      }
   }

   public boolean eliminar(Long id_mensaje) {
      if (!this.repository.existsById(id_mensaje)) {
         return false;
      } else {
         this.repository.deleteById(id_mensaje);
         return true;
      }
   }

   private UsuarioModel validarYBuscarUsuario(MensajeContactoModel datos) {
      if (datos != null && datos.getUsuario() != null && datos.getUsuario().getId_usuario() != null) {
         if (datos.getAsunto() != null && !datos.getAsunto().isBlank()) {
            if (datos.getMensaje() != null && !datos.getMensaje().isBlank()) {
               return datos.getFecha_mensaje() == null ? null : this.usuarioService.buscar(datos.getUsuario().getId_usuario());
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }
}
