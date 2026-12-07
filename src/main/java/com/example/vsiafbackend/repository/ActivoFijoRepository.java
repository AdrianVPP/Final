package com.example.vsiafbackend.repository;

import com.example.vsiafbackend.model.ActivoFijo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ActivoFijoRepository extends JpaRepository<ActivoFijo, Long> {
    Optional<ActivoFijo> findByCodigo(String codigo);
    boolean existsByCodigo(String codigo);
    List<ActivoFijo> findByEstado(String estado);
}