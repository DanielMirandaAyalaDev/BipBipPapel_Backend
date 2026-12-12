package com.example.bipbippapelBackend.controller;

import com.example.bipbippapelBackend.dto.MensajeContactoResponse;
import com.example.bipbippapelBackend.model.MensajeContactoModel;
import com.example.bipbippapelBackend.service.MensajeContactoService;
import java.util.ArrayList;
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
@RequestMapping({"/api/v1/mensajes-contacto"})
public class ControladorMensajeContacto {
   private final MensajeContactoService service;

   public ControladorMensajeContacto(MensajeContactoService service) {
      this.service = service;
   }

   @GetMapping
   public ResponseEntity<List<MensajeContactoResponse>> listar() {
      List<MensajeContactoResponse> mensajes = new ArrayList<>();

      for (MensajeContactoModel mensaje : this.service.listar()) {
         mensajes.add(new MensajeContactoResponse(mensaje));
      }

      return ResponseEntity.ok(mensajes);
   }

   @GetMapping({"/{id_mensaje}"})
   public ResponseEntity<MensajeContactoResponse> buscar(@PathVariable("id_mensaje") Long id_mensaje) {
      MensajeContactoModel resultado = this.service.buscar(id_mensaje);
      return resultado == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(new MensajeContactoResponse(resultado));
   }

   @PostMapping
   public ResponseEntity<MensajeContactoResponse> crear(@RequestBody MensajeContactoModel datos) {
      MensajeContactoModel resultado = this.service.crear(datos);
      return resultado == null ? ResponseEntity.badRequest().build() : ResponseEntity.status(HttpStatus.CREATED).body(new MensajeContactoResponse(resultado));
   }

   @PutMapping({"/{id_mensaje}"})
   public ResponseEntity<MensajeContactoResponse> actualizar(@PathVariable("id_mensaje") Long id_mensaje, @RequestBody MensajeContactoModel datos) {
      MensajeContactoModel resultado = this.service.actualizar(id_mensaje, datos);
      if (resultado == null) {
         return this.service.buscar(id_mensaje) == null ? ResponseEntity.notFound().build() : ResponseEntity.badRequest().build();
      } else {
         return ResponseEntity.ok(new MensajeContactoResponse(resultado));
      }
   }

   @DeleteMapping({"/{id_mensaje}"})
   public ResponseEntity<Void> eliminar(@PathVariable("id_mensaje") Long id_mensaje) {
      return !this.service.eliminar(id_mensaje) ? ResponseEntity.notFound().build() : ResponseEntity.ok().build();
   }
}
