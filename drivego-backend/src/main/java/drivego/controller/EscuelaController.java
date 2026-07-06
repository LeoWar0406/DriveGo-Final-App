package drivego.controller;

import drivego.config.ApiRoutes;
import drivego.dto.EscuelaDTO;
import drivego.entidades.Escuela;
import drivego.interfaces.IEscuelaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiRoutes.ESCUELAS)
@CrossOrigin("*")
public class EscuelaController {

    private final IEscuelaService escuelaService;

    public EscuelaController(IEscuelaService escuelaService) {
        this.escuelaService = escuelaService;
    }

    @GetMapping
    public ResponseEntity<List<EscuelaDTO>> listar(@RequestParam(required = false) String ciudad,
                                                   @RequestParam(required = false) String nombre) {
        return ResponseEntity.ok(escuelaService.listar(ciudad, nombre));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EscuelaDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(escuelaService.obtenerPorId(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<Escuela> guardar(@Valid @RequestBody EscuelaDTO escuelaDTO) {
        return ResponseEntity.ok(escuelaService.registrar(escuelaDTO));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<Escuela> actualizar(@PathVariable Long id, @Valid @RequestBody EscuelaDTO escuelaDTO) {
        return ResponseEntity.ok(escuelaService.actualizar(id, escuelaDTO));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        escuelaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
