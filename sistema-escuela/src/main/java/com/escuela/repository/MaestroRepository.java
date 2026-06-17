package com.escuela.repository;

import com.escuela.model.Maestro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MaestroRepository extends JpaRepository<Maestro, Long> {
    boolean existsByEmail(String email);
    boolean existsByTelefono(String telefono);

}
