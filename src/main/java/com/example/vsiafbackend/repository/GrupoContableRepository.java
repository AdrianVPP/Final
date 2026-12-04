package com.example.vsiafbackend.repository;

import com.example.vsiafbackend.model.GrupoContable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface GrupoContableRepository extends JpaRepository<GrupoContable, Integer> { // <-- Integer porque codcont es Integer
    List<GrupoContable> findAllByOrderByCodcontAsc();
}