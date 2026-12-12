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
@RequestMapping({"/api/v1/usuarios"})
public class ControladorUsuario {
   private final UsuarioService service;

   public ControladorUsuario(UsuarioService service) {
      this.service = service;
   }

   @GetMapping
   public ResponseEntity<List<UsuarioModel>> listar() {
      return ResponseEntity.ok(this.service.listar());
   }

   @GetMapping({"/{id_usuario}"})
   public ResponseEntity<UsuarioModel> buscar(@PathVariable("id_usuario") Long id_usuario) {
      UsuarioModel resultado = this.service.buscar(id_usuario);
      return resultado == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(resultado);
   }

   @PostMapping
   public ResponseEntity<UsuarioModel> crear(@RequestBody UsuarioModel datos) {
      UsuarioModel resultado = this.service.crear(datos);
      return resultado == null ? ResponseEntity.badRequest().build() : ResponseEntity.status(HttpStatus.CREATED).body(resultado);
   }

   @PutMapping({"/{id_usuario}"})
   public ResponseEntity<UsuarioModel> actualizar(@PathVariable("id_usuario") Long id_usuario, @RequestBody UsuarioModel datos) {
      UsuarioModel resultado = this.service.actualizar(id_usuario, datos);
      if (resultado == null) {
         return this.service.buscar(id_usuario) == null ? ResponseEntity.notFound().build() : ResponseEntity.badRequest().build();
      } else {
         return ResponseEntity.ok(resultado);
      }
   }

   @DeleteMapping({"/{id_usuario}"})
   public ResponseEntity<Void> eliminar(@PathVariable("id_usuario") Long id_usuario) {
      return !this.service.eliminar(id_usuario) ? ResponseEntity.notFound().build() : ResponseEntity.ok().build();
   }
}
