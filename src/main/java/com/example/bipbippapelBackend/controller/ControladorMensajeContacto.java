
package com.example.bipbippapelBackend.controller;

import com.example.bipbippapelBackend.model.MensajeContactoModel;
import com.example.bipbippapelBackend.service.MensajeContactoService;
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
    public ResponseEntity<List<MensajeContactoModel>> listar() {
        return ResponseEntity.ok(this.service.listar());
    }

    @GetMapping({"/{id_mensaje}"})
    public ResponseEntity<MensajeContactoModel> buscar(@PathVariable("id_mensaje") Long id_mensaje) {
        MensajeContactoModel resultado = this.service.buscar(id_mensaje);
        return resultado == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(resultado);
    }

    @PostMapping
    public ResponseEntity<MensajeContactoModel> crear(@RequestBody MensajeContactoModel datos) {
        MensajeContactoModel resultado = this.service.crear(datos);
        return resultado == null ? ResponseEntity.badRequest().build() : ResponseEntity.status(HttpStatus.CREATED).body(resultado);
    }

    @PutMapping({"/{id_mensaje}"})
    public ResponseEntity<MensajeContactoModel> actualizar(@PathVariable("id_mensaje") Long id_mensaje, @RequestBody MensajeContactoModel datos) {
        MensajeContactoModel resultado = this.service.actualizar(id_mensaje, datos);

        if (resultado == null) {
            return this.service.buscar(id_mensaje) == null ? ResponseEntity.notFound().build() : ResponseEntity.badRequest().build();
        } else {
            return ResponseEntity.ok(resultado);
        }
    }

    @DeleteMapping({"/{id_mensaje}"})
    public ResponseEntity<Void> eliminar(@PathVariable("id_mensaje") Long id_mensaje) {
        return !this.service.eliminar(id_mensaje) ? ResponseEntity.notFound().build() : ResponseEntity.ok().build();
    }
}
