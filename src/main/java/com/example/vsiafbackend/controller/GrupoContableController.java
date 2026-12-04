package com.example.vsiafbackend.controller;

import com.example.vsiafbackend.model.Auxiliar;
import com.example.vsiafbackend.model.GrupoContable;
import com.example.vsiafbackend.repository.GrupoContableRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/grupos-contables")
@CrossOrigin(origins = {"http://localhost:4200", "https://finalfrontend-m6e2.onrender.com"})
public class GrupoContableController {

    private final GrupoContableRepository repository;

    public GrupoContableController(GrupoContableRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<List<GrupoContable>> listar() {
        return ResponseEntity.ok(repository.findAllByOrderByCodcontAsc());
    }

    @GetMapping("/{grupo}")
    public ResponseEntity<GrupoContable> obtenerPorGrupo(@PathVariable Integer grupo) { // <-- Integer
        return repository.findById(grupo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{grupo}")
    public ResponseEntity<GrupoContable> modificar(
            @PathVariable Integer grupo,
            @RequestBody ModificarGrupoRequest request) {

        return repository.findById(grupo)
                .map(existente -> {
                    // Actualizar campos del grupo
                    if (request.observaciones() != null) {
                        existente.setObserv(request.observaciones());
                    }
                    if (request.depreciar() != null) {
                        existente.setDepreciar(request.depreciar());
                    }
                    if (request.actualiza() != null) {
                        existente.setActualizar(request.actualiza());
                    }

                    // Si el request trae una lista de auxiliares, la reemplazamos
                    if (request.auxiliares() != null && !request.auxiliares().isEmpty()) {
                        // 1. Borrar los auxiliares viejos
                        existente.getAuxiliares().clear();

                        // 2. Agregar los nuevos
                        for (AuxiliarRequest auxReq : request.auxiliares()) {
                            Auxiliar aux = new Auxiliar();
                            aux.setCodigo(auxReq.codigo());
                            aux.setNombreAuxiliar(auxReq.nombreAuxiliar());
                            aux.setVigente(true);
                            aux.setGrupoContable(existente);
                            existente.getAuxiliares().add(aux);
                        }
                    }

                    return ResponseEntity.ok(repository.save(existente));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    // Al crear un auxiliar nuevo: si no viene código o es <= 0, asigna 1 o el siguiente correlativo
    @PostMapping("/{grupo}/auxiliares")
    public ResponseEntity<?> agregarAuxiliar(
            @PathVariable Integer grupo,
            @RequestBody AuxiliarRequest request) {

        return repository.findById(grupo)
                .<ResponseEntity<?>>map(existente -> {
                    String nombreLimpio = request.nombreAuxiliar() == null ? "" : request.nombreAuxiliar().trim();
                    if (nombreLimpio.isEmpty()) {
                        return ResponseEntity.badRequest().body("El nombre del auxiliar es obligatorio");
                    }

                    if (esAuxiliarDuplicado(existente.getAuxiliares(), nombreLimpio, request.codigo(), null)) {
                        return ResponseEntity.status(409).body("ya se encuentra registrado este auxiliar");
                    }

                    int siguienteCodigo = existente.getAuxiliares().stream()
                            .map(Auxiliar::getCodigo)
                            .filter(c -> c != null)
                            .mapToInt(Integer::intValue)
                            .max()
                            .orElse(0) + 1;

                    int codigoAsignado = (request.codigo() != null && request.codigo() > 0)
                            ? request.codigo()
                            : siguienteCodigo;

                    Auxiliar aux = new Auxiliar();
                    aux.setCodigo(codigoAsignado);
                    aux.setNombreAuxiliar(nombreLimpio);
                    aux.setVigente(true);
                    aux.setGrupoContable(existente);

                    existente.getAuxiliares().add(aux);
                    return ResponseEntity.ok(repository.save(existente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Al modificar un auxiliar: NO cambia "codigo", solo "nombreAuxiliar"
    @PutMapping("/{grupo}/auxiliares/{codigoAuxiliar}")
    public ResponseEntity<?> modificarAuxiliar(
            @PathVariable Integer grupo,
            @PathVariable Integer codigoAuxiliar,
            @RequestBody ModificarAuxiliarRequest request) {

        return repository.findById(grupo)
                .<ResponseEntity<?>>map(existente -> {
                    String nombreLimpio = request.nombreAuxiliar() == null
                            ? ""
                            : request.nombreAuxiliar().trim();

                    if (nombreLimpio.isEmpty()) {
                        return ResponseEntity.badRequest().body("El nombre del auxiliar es obligatorio");
                    }

                    if (esAuxiliarDuplicado(existente.getAuxiliares(), nombreLimpio, null, codigoAuxiliar)) {
                        return ResponseEntity.status(409).body("ya se encuentra registrado este auxiliar");
                    }

                    boolean encontrado = existente.getAuxiliares().stream()
                            .filter(aux -> codigoAuxiliar.equals(aux.getCodigo()))
                            .findFirst()
                            .map(aux -> {
                                aux.setNombreAuxiliar(nombreLimpio);
                                return true;
                            })
                            .orElse(false);

                    if (!encontrado) {
                        return ResponseEntity.notFound().build();
                    }

                    return ResponseEntity.ok(repository.save(existente));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    // Método para crear un GRUPO completo (POST general)
    @PostMapping
    public ResponseEntity<GrupoContable> crear(@RequestBody GrupoContable grupo) {
        // Guarda el grupo con todos sus campos (codcont, nombre, vidautil, etc.)
        return ResponseEntity.ok(repository.save(grupo));
    }
    @DeleteMapping("/{grupo}/auxiliares/{codigoAuxiliar}")
    public ResponseEntity<?> eliminarAuxiliar(  // <-- Cambia a ResponseEntity<?>
                                                @PathVariable Integer grupo,
                                                @PathVariable Integer codigoAuxiliar) {

        return repository.findById(grupo)
                .map(existente -> {
                    boolean eliminado = existente.getAuxiliares().removeIf(
                            aux -> aux.getCodigo().equals(codigoAuxiliar)
                    );

                    if (eliminado) {
                        repository.save(existente);
                        return ResponseEntity.ok(existente);
                    } else {
                        return ResponseEntity.notFound().build();
                    }
                })
                .orElse(ResponseEntity.notFound().build());
    }
    private boolean esAuxiliarDuplicado(
            List<Auxiliar> existentes,
            String nombreNuevo,
            Integer codigoNuevo,
            Integer codigoExcluir) {

        String nombreNorm = nombreNuevo == null ? "" : nombreNuevo.trim().toLowerCase();

        for (Auxiliar aux : existentes) {
            if (codigoExcluir != null && codigoExcluir.equals(aux.getCodigo())) {
                continue;
            }
            String nombreExistente = aux.getNombreAuxiliar() == null
                    ? ""
                    : aux.getNombreAuxiliar().trim().toLowerCase();

            boolean mismoNombre = !nombreNorm.isEmpty() && nombreNorm.equals(nombreExistente);
            boolean mismoCodigo = codigoNuevo != null
                    && codigoNuevo > 0
                    && codigoNuevo.equals(aux.getCodigo());

            if (mismoNombre || mismoCodigo) {
                return true;
            }
        }
        return false;
    }

    public record ModificarGrupoRequest(
            String observaciones,
            Boolean depreciar,
            Boolean actualiza,
            List<AuxiliarRequest> auxiliares  // <-- Agregar esto
    ) {}

    public record AuxiliarRequest(
            Integer codigo,
            String nombreAuxiliar
    ) {}

    public record ModificarAuxiliarRequest(
            String nombreAuxiliar
    ) {}
}