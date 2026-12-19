package com.example.bipbippapelBackend.controller;

import com.example.bipbippapelBackend.model.UsuarioModel;
import com.example.bipbippapelBackend.service.UsuarioService;
import java.util.List;
import java.util.Map;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/bipbippapel/v1/usuarios"})
public class ControladorUsuario {
   private final UsuarioService service;

   public ControladorUsuario(UsuarioService service) {
      this.service = service;
   }

   private Map<String, Object> identidad(UsuarioModel usuario) {
      return Map.of("id_usuario", usuario.getId_usuario(),
            "nombre", usuario.getNombre_completo_usuario() == null ? "" : usuario.getNombre_completo_usuario(),
            "administrador", service.esAdmin(usuario), "gestionaRoles", service.gestionaRoles(usuario));
   }

   @PostMapping("/sesion")
   public Map<String, Object> iniciar(@RequestBody UsuarioModel datos, HttpServletRequest request) {
      UsuarioModel usuario = service.autenticar(datos);
      if (usuario == null) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
      HttpSession anterior = request.getSession(false);
      if (anterior != null) anterior.invalidate();
      HttpSession sesion = request.getSession(true);
      sesion.setAttribute("usuarioId", usuario.getId_usuario());
      sesion.setMaxInactiveInterval(1800);
      return identidad(usuario);
   }

   @GetMapping("/sesion")
   public Map<String, Object> actual(HttpServletRequest request) {
      return identidad((UsuarioModel) request.getAttribute("usuarioActual"));
   }

   @DeleteMapping("/sesion")
   public ResponseEntity<Void> salir(HttpServletRequest request) {
      HttpSession sesion = request.getSession(false);
      if (sesion != null) sesion.invalidate();
      return ResponseEntity.noContent().build();
   }

   @PutMapping("/{id_usuario}/rol")
   public UsuarioModel cambiarRol(@PathVariable("id_usuario") Long id, @RequestBody UsuarioModel datos) {
      return service.asignarRol(id, datos.getRol_usuario());
   }

   @GetMapping
   public List<UsuarioModel> listar() {
      return service.listar();
   }

   @GetMapping({"/{id_usuario}"})
   public UsuarioModel buscar(@PathVariable("id_usuario") Long id_usuario) {
      return  service.buscar(id_usuario);
   }

   @PostMapping
   public UsuarioModel crear(@RequestBody UsuarioModel datos) {
      return   service.crear(datos);
   }

   @PutMapping({"/{id_usuario}"})
   public UsuarioModel actualizar(@PathVariable("id_usuario") Long id_usuario, @RequestBody UsuarioModel datos) {
      return service.actualizar(id_usuario, datos);
   }

   @DeleteMapping({"/{id_usuario}"})
   public String eliminar(@PathVariable("id_usuario") Long id_usuario) {
      return !this.service.eliminar(id_usuario) ? "Se elimino el usuario": "Error al eliminar el usuario";
   }
}
