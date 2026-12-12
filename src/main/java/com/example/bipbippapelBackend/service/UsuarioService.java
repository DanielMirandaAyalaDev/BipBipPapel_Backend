package com.example.bipbippapelBackend.service;

import com.example.bipbippapelBackend.model.UsuarioModel;
import com.example.bipbippapelBackend.repository.UsuarioRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
   private final UsuarioRepository repository;

   public UsuarioService(UsuarioRepository repository) {
      this.repository = repository;
   }

   public List<UsuarioModel> listar() {
      return this.repository.findAll();
   }

   public UsuarioModel buscar(Long id_usuario) {
      Optional<UsuarioModel> usuario = this.repository.findById(id_usuario);
      return usuario.isEmpty() ? null : usuario.get();
   }

   public UsuarioModel crear(UsuarioModel datos) {
      if (this.datosValidos(datos) && datos.getContrasenia() != null) {
         datos.setId_usuario((Long)null);
         return this.repository.save(datos);
      } else {
         return null;
      }
   }

   public UsuarioModel actualizar(Long id_usuario, UsuarioModel datos) {
      UsuarioModel usuario = this.buscar(id_usuario);
      if (usuario != null && this.datosValidos(datos)) {
         usuario.setNombre_completo_usuario(datos.getNombre_completo_usuario());
         usuario.setRol_usuario(datos.getRol_usuario());
         usuario.setCorreo_usuario(datos.getCorreo_usuario());
         usuario.setTelefono_usuario(datos.getTelefono_usuario());
         if (datos.getContrasenia() != null) {
            usuario.setContrasenia(datos.getContrasenia());
         }

         return this.repository.save(usuario);
      } else {
         return null;
      }
   }

   public boolean eliminar(Long id_usuario) {
      if (!this.repository.existsById(id_usuario)) {
         return false;
      } else {
         this.repository.deleteById(id_usuario);
         return true;
      }
   }

   private boolean datosValidos(UsuarioModel datos) {
      if (datos != null && datos.getTelefono_usuario() != null && !datos.getTelefono_usuario().isBlank()) {
         return datos.getContrasenia() == null || !datos.getContrasenia().isBlank();
      } else {
         return false;
      }
   }
}
