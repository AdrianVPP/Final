package com.example.vsiafbackend.repository;

import com.example.vsiafbackend.model.Auxiliar;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuxiliarRepository extends JpaRepository<Auxiliar, Long> {
    boolean existsByNombreIgnoreCase(String nombre);
    boolean existsByNombreIgnoreCaseAndIdNot(String nombre, Long id);
}