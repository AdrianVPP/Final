package com.example.vsiafbackend.activos;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "ufv_indices")
public class Ufv {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    @Column(nullable = false, unique = true)
    public LocalDate fecha;
    @Column(nullable = false)
    public Double valor;
}