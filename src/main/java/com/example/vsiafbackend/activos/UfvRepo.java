package com.example.vsiafbackend.activos;

import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.Optional;

public interface UfvRepo extends JpaRepository<Ufv, Long> {
    Optional<Ufv> findByFecha(LocalDate fecha);
    Optional<Ufv> findFirstByFechaLessThanOrderByFechaDesc(LocalDate fecha);
    Optional<Ufv> findFirstByFechaGreaterThanOrderByFechaAsc(LocalDate fecha);
}