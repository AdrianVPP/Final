package com.example.vsiafbackend.repository;

import com.example.vsiafbackend.model.ActivoFijo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ActivoFijoRepository extends JpaRepository<ActivoFijo, Long> {
}