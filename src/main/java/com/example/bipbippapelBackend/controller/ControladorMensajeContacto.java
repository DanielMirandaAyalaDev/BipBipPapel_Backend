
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
@RequestMapping({"/bipbippapel/v1/mensajes-contacto"})
public class ControladorMensajeContacto {

    private final MensajeContactoService service;

    public ControladorMensajeContacto(MensajeContactoService service) {
        this.service = service;
    }

    @GetMapping
    public  List<MensajeContactoModel> listar() {
        return service.listar();
    }

    @GetMapping({"/{id_mensaje}"})
    public MensajeContactoModel buscar(@PathVariable("id_mensaje") Long id_mensaje) {
        return  service.buscar(id_mensaje);

    }

    @PostMapping
    public MensajeContactoModel crear(@RequestBody MensajeContactoModel datos) {
        return service.crear(datos);

    }

    @PutMapping({"/{id_mensaje}"})
    public MensajeContactoModel actualizar(@PathVariable("id_mensaje") Long id_mensaje, @RequestBody MensajeContactoModel datos) {
        MensajeContactoModel resultado = service.actualizar(id_mensaje, datos);
            return service.buscar(id_mensaje) == null ? resultado : null;
    }

    @DeleteMapping({"/{id_mensaje}"})
    public String eliminar(@PathVariable("id_mensaje") Long id_mensaje) {
        return service.eliminar(id_mensaje) ? "Mensaje al contacto correcto" :"hubo un error al enviar el mensaje";
    }
}
