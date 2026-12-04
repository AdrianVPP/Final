package com.example.vsiafbackend;

import com.example.vsiafbackend.model.GrupoContable;
import com.example.vsiafbackend.repository.GrupoContableRepository;
import com.opencsv.CSVReader;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Configuration
public class DataSeederConfig {

    @Bean
    CommandLineRunner cargarGruposDesdeCsv(GrupoContableRepository repository) {
        return args -> {
            ClassPathResource resource = new ClassPathResource("grupos.csv");
            try (CSVReader reader = new CSVReader(
                    new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {
                List<String[]> filas = reader.readAll();
                // Saltar la cabecera (fila 0)
                for (int i = 1; i < filas.size(); i++) {
                    String[] cols = filas.get(i);
                    if (cols.length < 6) continue;

                    Integer codCont = Integer.parseInt(cols[0].trim());
                    String nombre = cols[1].trim();
                    Integer vidautil = Integer.parseInt(cols[2].trim());
                    String observ = cols[3].trim();
                    boolean depreciar = Boolean.parseBoolean(cols[4].trim());
                    boolean actualizar = Boolean.parseBoolean(cols[5].trim());

                    if (!repository.existsById(codCont)) {
                        GrupoContable entity = new GrupoContable();
                        entity.setCodcont(codCont);
                        entity.setNombre(nombre);
                        entity.setVidautil(vidautil);
                        entity.setObserv(observ);
                        entity.setDepreciar(depreciar);
                        entity.setActualizar(actualizar);
                        repository.save(entity);
                    }
                }
                System.out.println("¡Datos cargados exitosamente desde el CSV!");
            } catch (Exception e) {
                System.err.println("Error al cargar CSV: " + e.getMessage());
                e.printStackTrace();
            }
        };
    }
}