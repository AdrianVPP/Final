package com.example.vsiafbackend.activos;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class UfvSeeder implements CommandLineRunner {

    private final UfvRepo repo;

    public UfvSeeder(UfvRepo repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        if (repo.count() > 0) return;
        punto(2011, 6, 30, 1.63710);
        punto(2011, 8, 29, 1.66635);
        punto(2013, 3, 10, 1.81688);
        punto(2013, 4, 11, 1.82467);
        punto(2013, 10, 10, 1.87054);
        punto(2013, 10, 14, 1.87194);
        punto(2013, 10, 15, 1.87229);
        punto(2013, 10, 22, 1.87474);
        punto(2026, 12, 6, 2.35998);
    }

    private void punto(int a, int m, int d, double valor) {
        Ufv u = new Ufv();
        u.fecha = LocalDate.of(a, m, d);
        u.valor = valor;
        repo.save(u);
    }
}