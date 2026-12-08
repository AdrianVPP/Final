package com.example.vsiafbackend.activos;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ActivoRepo extends JpaRepository<Activo, Long> {
    boolean existsByCodigoIgnoreCase(String codigo);
    long countByOficinaId(Long oficinaId);
    long countByResponsableId(Long responsableId);
}