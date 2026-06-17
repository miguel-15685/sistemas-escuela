package com.escuela.controller;


import com.escuela.model.Maestro;
import com.escuela.service.MaestroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/maestros")
public class MaestroController {

    private final MaestroService maestroService;

    public MaestroController(MaestroService maestroService) {
        this.maestroService = maestroService;
    }

    @PostMapping
    public ResponseEntity<?> crearMaestro(@RequestBody Maestro nuevoMastreo) {
        try {
            Maestro maestroGuardado = maestroService.registrarMaestro(nuevoMastreo);
            return new ResponseEntity<>(maestroGuardado, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Maestro>> obtenerMaestro() {
        List<Maestro> lista = maestroService.listarTodos();
        return ResponseEntity.ok(lista);
    }
}
