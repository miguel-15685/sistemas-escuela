package com.escuela.service;

import com.escuela.model.Aula;
import com.escuela.repository.AulaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AulaService {

    private final AulaRepository aulaRepository;

    public AulaService(AulaRepository aulaRepository) {
        this.aulaRepository = aulaRepository;
    }

    public Aula registrarAula(Aula nuevaAula) {
        if (aulaRepository.existsByNombre(nuevaAula.getNombre())) {
            throw new IllegalArgumentException("Error: El nombre del aula ya existe.");
        }
        return aulaRepository.save(nuevaAula);
    }

    public List<Aula> listarTodas() {
        return aulaRepository.findAll();
    }
}
