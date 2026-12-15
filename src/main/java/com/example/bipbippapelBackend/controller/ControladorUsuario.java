package com.example.bipbippapelBackend.controller;

import com.example.bipbippapelBackend.model.UsuarioModel;
import com.example.bipbippapelBackend.service.UsuarioService;
import java.util.List;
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
