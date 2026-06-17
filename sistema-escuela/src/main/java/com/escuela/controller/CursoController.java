package com.escuela.controller;

import com.escuela.model.Curso;
import com.escuela.service.CursoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @PostMapping
    public ResponseEntity<?> crearCurso(@RequestBody Curso nuevoCurso) {
        try {
            Curso cursoGuardado = cursoService.registrarCurso(nuevoCurso);
            return new ResponseEntity<>(cursoGuardado, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
        @GetMapping
        public ResponseEntity<List<Curso>> obtenerCursos() {
            List<Curso> lista = cursoService.listarTodos();
            return ResponseEntity.ok(lista);
    }
}
