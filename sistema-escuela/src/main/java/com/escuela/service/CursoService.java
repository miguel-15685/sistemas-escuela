package com.escuela.service;

import com.escuela.model.Curso;
import com.escuela.repository.CursoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;

        public CursoService(CursoRepository cursoRepository) {
            this.cursoRepository = cursoRepository;
        }

        public Curso registrarCurso(Curso nuevoCurso) {
            if (cursoRepository.existsByNombre(nuevoCurso.getNombre())) {
                throw new IllegalArgumentException("Error: El nombre del curso ya existe.");
            }
            return cursoRepository.save(nuevoCurso);
        }

        public List<Curso> listarTodos() {
            return cursoRepository.findAll();
        }

    }

