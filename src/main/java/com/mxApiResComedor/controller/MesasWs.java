package com.mxApiResComedor.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mxApiResComedor.entity.Mesas;
import com.mxApiResComedor.service.MesasServImp;

@RestController
@RequestMapping(path = "api/rest/mesas")
@CrossOrigin
public class MesasWs {

    @Autowired
    MesasServImp mesasServImp;

    @GetMapping(path = "listar")
    public List<Mesas> listar() {
        return mesasServImp.listar();
    }

    @PostMapping(path = "guardar")
    public ResponseEntity<?> guardar(@RequestBody Mesas mesa) {
        try {
            String response = mesasServImp.guardar(mesa);

            if (response.equals("idMesaExiste"))
                return new ResponseEntity<String>("No se guardo, ya existe ese idMesa", HttpStatus.OK);
            else if (response.equals("numMesaExiste"))
                return new ResponseEntity<String>("No se guardo, ya existe ese numMesa", HttpStatus.OK);
            else if (response.equals("idMeseroNoExiste"))
                return new ResponseEntity<String>("No se guardo, no existe ese idMesero", HttpStatus.OK);
            else {
                Mesas mesaGuardada = mesasServImp.buscar(mesa.getId());
                return new ResponseEntity<Mesas>(mesaGuardada, HttpStatus.CREATED);
            }

        } catch (Exception e) {
            return new ResponseEntity<String>("Error al guardar " + e.getMessage(), HttpStatus.OK);
        }
    }

    @PostMapping(path = "buscarXid")
    public ResponseEntity<?> buscarXid(@RequestBody Mesas mesa) {
        Mesas mesaEnc = mesasServImp.buscar(mesa.getId());

        if (mesaEnc == null)
            return new ResponseEntity<String>("Ese idMesa no existe", HttpStatus.OK);
        else
            return new ResponseEntity<Mesas>(mesaEnc, HttpStatus.OK);
    }

    @PutMapping(path = "editar")
    public ResponseEntity<?> editar(@RequestBody Mesas mesa) {
        String response = mesasServImp.editar(mesa);

        if (response.equals("idMesaNoExiste"))
            return new ResponseEntity<String>("No se edito, no existe ese idMesa", HttpStatus.OK);
        else if (response.equals("idMeseroNoExiste"))
            return new ResponseEntity<String>("No se edito, no existe ese idMesero", HttpStatus.OK);
        else if (response.equals("numMesaExiste"))
            return new ResponseEntity<String>("No se edito, ya existe ese numMesa", HttpStatus.OK);
        else {
            Mesas mesaEditada = mesasServImp.buscar(mesa.getId());
            return new ResponseEntity<Mesas>(mesaEditada, HttpStatus.OK);
        }
    }

    @DeleteMapping(path = "{id}")
    public ResponseEntity<String> eliminar(@PathVariable("id") Integer id) {
        String response = mesasServImp.eliminar(id);

        if (response.equals("idMesaNoExiste"))
            return new ResponseEntity<String>("No se elimino, no existe ese idMesa", HttpStatus.OK);
        else
            return new ResponseEntity<String>("Se elimino", HttpStatus.OK);
    }
}