package com.escuela.service;

import com.escuela.model.Maestro;
import com.escuela.repository.MaestroRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MaestroService {

    private final MaestroRepository maestroRepository;

    public MaestroService(MaestroRepository maestroRepository) {
        this.maestroRepository = maestroRepository;
    }

    public Maestro registrarMaestro(Maestro nuevoMaestro) {
        if (maestroRepository.existsByEmail(nuevoMaestro.getEmail())) {
            throw new IllegalArgumentException("Error: El email ya esta registrado con otro maestro.");
        }

        if (maestroRepository.existsByTelefono(nuevoMaestro.getTelefono())) {
            throw new IllegalArgumentException("Error; El telefono ya esta registradocon otro maestro.");
        }

        return maestroRepository.save(nuevoMaestro);
    }

    public List<Maestro> listarTodos() {
        return maestroRepository.findAll();
    }
}
