package com.example.bipbippapelBackend.service;

import com.example.bipbippapelBackend.model.UsuarioModel;
import com.example.bipbippapelBackend.repository.UsuarioRepository;
import java.util.List;
import java.util.Base64;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.security.GeneralSecurityException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
   private final UsuarioRepository repository;

   private final Long principal;
   private static final SecureRandom ALEATORIO = new SecureRandom();
   private static final String PREFIJO = "pbkdf2-sha256:600000:";

   public UsuarioService(UsuarioRepository repository, @Value("${bbp.admin.principal.id:0}") Long id) {
      this.repository = repository;
      // Nunca reservar privilegios para un ID que aún no existe.
      principal = id > 0 && repository.existsById(id) ? id : null;
   }

   public List<UsuarioModel> listar() {
      return this.repository.findAll();
   }

   public UsuarioModel buscar(Long id_usuario) {
      return this.repository.findById(id_usuario).orElse(null);
   }

   public boolean gestionaRoles(UsuarioModel usuario) {
      return principal != null && principal.equals(usuario.getId_usuario());
   }

   public boolean esAdmin(UsuarioModel usuario) {
      return gestionaRoles(usuario) || "ADMIN".equals(usuario.getRol_usuario());
   }

   private byte[] derivar(String clave, byte[] sal) {
      PBEKeySpec spec = new PBEKeySpec(clave.toCharArray(), sal, 600000, 256);
      try {
         return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
      } catch (GeneralSecurityException e) {
         throw new IllegalStateException(e);
      } finally {
         spec.clearPassword();
      }
   }

   private String proteger(String clave) {
      if (clave == null || clave.isBlank() || clave.length() < 8 || clave.length() > 15) {
         throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
      }
      byte[] sal = new byte[16];
      ALEATORIO.nextBytes(sal);
      Base64.Encoder codificador = Base64.getEncoder();
      return PREFIJO + codificador.encodeToString(sal) + ":" + codificador.encodeToString(derivar(clave, sal));
   }

   public UsuarioModel autenticar(UsuarioModel datos) {
      String clave = datos.getContrasenia();
      if (datos.getCorreo_usuario() == null || clave == null || clave.isBlank() || clave.length() > 15) return null;
      List<UsuarioModel> lista = repository.porCorreo(datos.getCorreo_usuario().trim());
      if (lista.size() != 1) return null;
      UsuarioModel usuario = lista.get(0);
      String guardada = usuario.getContrasenia();
      if (!guardada.startsWith(PREFIJO)) return null;
      String[] partes = guardada.substring(PREFIJO.length()).split(":");
      if (partes.length != 2) return null;
      try {
         byte[] sal = Base64.getDecoder().decode(partes[0]);
         byte[] hash = Base64.getDecoder().decode(partes[1]);
         return MessageDigest.isEqual(hash, derivar(clave, sal)) ? usuario : null;
      } catch (IllegalArgumentException e) {
         return null;
      }
   }

   public synchronized UsuarioModel crear(UsuarioModel datos) {
      if (datos.getId_usuario() != null || datos.getCorreo_usuario() == null ||
            !datos.getCorreo_usuario().trim().matches("[^@ ]+@[^@ ]+[.][^@ ]+") || !datosValidos(datos)) {
         throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
      }
      datos.setCorreo_usuario(datos.getCorreo_usuario().trim());
      if (!repository.porCorreo(datos.getCorreo_usuario()).isEmpty()) {
         throw new ResponseStatusException(HttpStatus.CONFLICT);
      }
      datos.setRol_usuario("CLIENTE");
      datos.setContrasenia(proteger(datos.getContrasenia()));
      return repository.save(datos);
   }

   public UsuarioModel asignarRol(Long id, String rol) {
      if (!"ADMIN".equals(rol) && !"CLIENTE".equals(rol)) {
         throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
      }
      UsuarioModel usuario = repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
      if (gestionaRoles(usuario)) throw new ResponseStatusException(HttpStatus.FORBIDDEN);
      usuario.setRol_usuario(rol);
      return repository.save(usuario);
   }

   public UsuarioModel actualizar(Long id_usuario, UsuarioModel datos) {
      UsuarioModel usuario = this.buscar(id_usuario);
      if (usuario != null && gestionaRoles(usuario)) throw new ResponseStatusException(HttpStatus.FORBIDDEN);
      if (usuario != null && this.datosValidos(datos)) {
         usuario.setNombre_completo_usuario(datos.getNombre_completo_usuario());

         usuario.setCorreo_usuario(datos.getCorreo_usuario());
         usuario.setTelefono_usuario(datos.getTelefono_usuario());
         if (datos.getContrasenia() != null) {
            usuario.setContrasenia(proteger(datos.getContrasenia()));
         }

         return this.repository.save(usuario);
      } else {
         return null;
      }
   }

   public boolean eliminar(Long id_usuario) {
      if (id_usuario.equals(principal)) throw new ResponseStatusException(HttpStatus.FORBIDDEN);
      if (!this.repository.existsById(id_usuario)) {
         return true;
      } else {
         this.repository.deleteById(id_usuario);
         return false;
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
