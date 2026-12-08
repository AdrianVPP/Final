package com.example.vsiafbackend.activos;

import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api/activos-fijos")
public class ActivosController {

    private static final Set<String> ESTADOS = Set.of("Bueno", "Regular", "Malo");

    public record Transferencia(Long oficinaId, Long responsableId, String cargo) {}

    private final ActivoRepo repo;

    public ActivosController(ActivoRepo repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Activo> listar() {
        return repo.findAll(Sort.by("id"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(@PathVariable Long id) {
        Activo a = repo.findById(id).orElse(null);
        return a == null ? error(404, "Activo no encontrado") : ResponseEntity.ok(a);
    }

    // Para que Oficinas/Responsables sepa si se puede inactivar (manual págs. 20-21)
    @GetMapping("/relacionados")
    public Map<String, Long> relacionados(@RequestParam(required = false) Long oficinaId,
                                          @RequestParam(required = false) Long responsableId) {
        long n = oficinaId != null ? repo.countByOficinaId(oficinaId)
                : responsableId != null ? repo.countByResponsableId(responsableId) : 0;
        return Map.of("cantidad", n);
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Activo d) {
        String err = validar(d);
        if (err != null) return error(400, err);
        d.codigo = d.codigo.trim();
        if (repo.existsByCodigoIgnoreCase(d.codigo)) return error(409, "El código ya existe, no puede repetirse");
        d.id = null;
        d.estado = "ELABORADO";
        d.incEspecial = false;
        return ResponseEntity.ok(repo.save(d));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> editar(@PathVariable Long id, @RequestBody Activo d) {
        Activo a = repo.findById(id).orElse(null);
        if (a == null) return error(404, "Activo no encontrado");

        if ("APROBADO".equals(a.estado)) {
            // APROBADO: solo datos literales (manual pág. 26)
            if (vacio(d.descripcion)) return error(400, "Debe ingresar la descripción");
            if (vacio(d.estadoActivo) || !ESTADOS.contains(d.estadoActivo))
                return error(400, "Debe seleccionar el estado del activo (Bueno, Regular o Malo)");
            if (vacio(d.orgFinanciador)) return error(400, "Debe seleccionar un Organismo Financiador");
            a.descripcion = d.descripcion.trim();
            a.estadoActivo = d.estadoActivo;
            a.observaciones = d.observaciones;
            a.idBien = d.idBien;
            a.orgFinanciador = d.orgFinanciador;
            a.nroConvenio = d.nroConvenio;
            return ResponseEntity.ok(repo.save(a));
        }

        // ELABORADO: todo se puede modificar menos el código
        String err = validar(d);
        if (err != null) return error(400, err);
        a.codigoAdi = d.codigoAdi;
        a.fechaIncorporacion = d.fechaIncorporacion;
        a.indiceUfv = d.indiceUfv;
        a.descripcion = d.descripcion.trim();
        a.grupoId = d.grupoId;
        a.auxiliarId = d.auxiliarId;
        a.oficinaId = d.oficinaId;
        a.responsableId = d.responsableId;
        a.cargo = d.cargo;
        a.estadoActivo = d.estadoActivo;
        a.observaciones = d.observaciones;
        a.depreciar = d.depreciar;
        a.actualizar = d.actualizar;
        a.idBien = d.idBien;
        a.orgFinanciador = d.orgFinanciador;
        a.nroConvenio = d.nroConvenio;
        a.costoInicial = d.costoInicial;
        a.depAcuInicial = d.depAcuInicial;
        a.vidaAnios = d.vidaAnios;
        a.porcDep = d.porcDep;
        return ResponseEntity.ok(repo.save(a));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        Activo a = repo.findById(id).orElse(null);
        if (a == null) return error(404, "Activo no encontrado");
        if ("APROBADO".equals(a.estado))
            return error(409, "Un activo APROBADO no puede eliminarse; use Baja por Error de Transcripción");
        repo.delete(a);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/aprobar")
    public ResponseEntity<?> aprobar(@PathVariable Long id) {
        Activo a = repo.findById(id).orElse(null);
        if (a == null) return error(404, "Activo no encontrado");
        if ("APROBADO".equals(a.estado)) return error(409, "El activo ya está APROBADO");
        a.estado = "APROBADO";
        return ResponseEntity.ok(repo.save(a));
    }

    // Transferencia entre oficinas y/o responsables (manual pág. 27); permitida también en APROBADO
    @PutMapping("/{id}/transferir")
    public ResponseEntity<?> transferir(@PathVariable Long id, @RequestBody Transferencia t) {
        Activo a = repo.findById(id).orElse(null);
        if (a == null) return error(404, "Activo no encontrado");
        if (t.oficinaId() == null) return error(400, "Debe seleccionar la nueva oficina");
        if (t.responsableId() == null) return error(400, "Debe seleccionar el nuevo responsable");
        a.oficinaId = t.oficinaId();
        a.responsableId = t.responsableId();
        a.cargo = t.cargo();
        return ResponseEntity.ok(repo.save(a));
    }

    private String validar(Activo d) {
        if (vacio(d.codigo)) return "Debe ingresar el código del activo";
        if (d.fechaIncorporacion == null) return "Debe ingresar la fecha de incorporación";
        if (vacio(d.descripcion)) return "Debe ingresar la descripción";
        if (d.grupoId == null) return "Debe seleccionar un grupo contable";
        if (d.auxiliarId == null) return "Debe seleccionar un auxiliar";
        if (d.oficinaId == null) return "Debe seleccionar una oficina";
        if (d.responsableId == null) return "Debe seleccionar un responsable";
        if (vacio(d.estadoActivo) || !ESTADOS.contains(d.estadoActivo))
            return "Debe seleccionar el estado del activo (Bueno, Regular o Malo)";
        if (vacio(d.orgFinanciador)) return "Debe seleccionar un Organismo Financiador";
        if (d.costoInicial == null || d.costoInicial <= 0) return "El costo inicial debe ser mayor a 0";
        return null;
    }

    private boolean vacio(String s) { return s == null || s.isBlank(); }

    private ResponseEntity<Object> error(int status, String mensaje) {
        return ResponseEntity.status(status).body(Map.of("mensaje", mensaje));
    }
}