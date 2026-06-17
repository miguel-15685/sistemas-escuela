package com.escuela.controller;

import com.escuela.model.Aula;
import com.escuela.service.AulaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aulas")
public class AulaController {

    private final AulaService aulaService;

    public AulaController(AulaService aulaService) {
        this.aulaService = aulaService;
    }

    @PostMapping
    public ResponseEntity<?> crearAula(@RequestBody Aula nuevaAula) {
        try {
            Aula aulaGuardada = aulaService.registrarAula(nuevaAula);
            return new ResponseEntity<>(aulaGuardada, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Aula>> obtenerAulas() {
        List<Aula> lista = aulaService.listarTodas();
        return ResponseEntity.ok(lista);
    }
}
