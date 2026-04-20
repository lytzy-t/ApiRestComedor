package com.mxApiResComedor.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mxApiResComedor.entity.Mesero;
import com.mxApiResComedor.service.MeseroServImp;

@RestController
@RequestMapping(path = "api/rest/mesero")
@CrossOrigin
public class MeseroWs {

    @Autowired
    MeseroServImp meseroServImp;

    @GetMapping(path = "listar")
    public List<Mesero> listar() {
        return meseroServImp.listar();
    }

    @PostMapping(path = "guardar")
    public ResponseEntity<?> guardar(@RequestBody Mesero mesero) {
        try {
            String response = meseroServImp.guardar(mesero);

            if (response.equals("idExiste"))
                return new ResponseEntity<String>("No se guardo, ya existe ese id", HttpStatus.OK);
            else if (response.equals("nombreCompletoExiste"))
                return new ResponseEntity<String>("No se guardo, ya existe ese nombre completo", HttpStatus.OK);
            else {
                Mesero meseroGuardado = meseroServImp.buscar(mesero.getId());
                return new ResponseEntity<Mesero>(meseroGuardado, HttpStatus.CREATED);
            }

        } catch (Exception e) {
            return new ResponseEntity<String>("Error al guardar " + e.getMessage(), HttpStatus.OK);
        }
    }

    @PostMapping(path = "buscarXid")
    public ResponseEntity<?> buscarXid(@RequestBody Mesero mesero) {
        Mesero meseroEnc = meseroServImp.buscar(mesero.getId());

        if (meseroEnc == null)
            return new ResponseEntity<String>("Ese id no existe", HttpStatus.OK);
        else
            return new ResponseEntity<Mesero>(meseroEnc, HttpStatus.OK);
    }

    @PutMapping(path = "editar")
    public ResponseEntity<?> editar(@RequestBody Mesero mesero) {
        String response = meseroServImp.editar(mesero);

        if (response.equals("idNoExiste"))
            return new ResponseEntity<String>("No se edito, no existe ese id", HttpStatus.OK);
        else if (response.equals("nombreCompletoExiste"))
            return new ResponseEntity<String>("No se edito, ya existe ese nombre completo", HttpStatus.OK);
        else {
            Mesero meseroEditado = meseroServImp.buscar(mesero.getId());
            return new ResponseEntity<Mesero>(meseroEditado, HttpStatus.OK);
        }
    }

    @DeleteMapping(path = "{id}")
    public ResponseEntity<String> eliminar(@PathVariable("id") Integer id) {
        String response = meseroServImp.eliminar(id);

        if (response.equals("idNoExiste"))
            return new ResponseEntity<String>("No se elimino, no existe ese id", HttpStatus.OK);
        else if (response.equals("meseroConMesas"))
            return new ResponseEntity<String>("No se elimino, ese mesero tiene mesas asignadas", HttpStatus.OK);
        else
            return new ResponseEntity<String>("Se elimino", HttpStatus.OK);
    }
}