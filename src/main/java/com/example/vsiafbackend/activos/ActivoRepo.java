package com.example.vsiafbackend.activos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ActivoRepo extends JpaRepository<Activo, Long>, JpaSpecificationExecutor<Activo> {
    boolean existsByCodigoIgnoreCase(String codigo);
    long countByOficinaId(Long oficinaId);
    long countByResponsableId(Long responsableId);
}