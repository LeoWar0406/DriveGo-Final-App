package drivego.controller;

import drivego.config.ApiRoutes;
import drivego.dto.ReservaDTO;
import drivego.dto.ReservaDetalleDTO;
import drivego.entidades.Usuario;
import drivego.excepciones.BadRequestException;
import drivego.interfaces.IReservaService;
import drivego.interfaces.IUsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiRoutes.RESERVAS)
@CrossOrigin("*")
public class ReservaController {

    private final IReservaService reservaService;
    private final IUsuarioService usuarioService;

    public ReservaController(IReservaService reservaService, IUsuarioService usuarioService) {
        this.reservaService = reservaService;
        this.usuarioService = usuarioService;
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @PostMapping
    public ResponseEntity<ReservaDetalleDTO> crear(@Valid @RequestBody ReservaDTO reservaDTO, Authentication authentication) {
        return ResponseEntity.ok(reservaService.registrarParaUsuario(reservaDTO, authentication.getName()));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<ReservaDetalleDTO>> listar() {
        return ResponseEntity.ok(reservaService.listar());
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/me")
    public ResponseEntity<List<ReservaDetalleDTO>> listarMisReservas(Authentication authentication) {
        return ResponseEntity.ok(reservaService.listarPorUsuarioEmail(authentication.getName()));
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<ReservaDetalleDTO> obtenerPorId(@PathVariable Long id, Authentication authentication) {
        ReservaDetalleDTO dto = reservaService.obtenerPorId(id);
        if (!esAdmin(authentication) && !dto.getUsuarioEmail().equalsIgnoreCase(authentication.getName())) {
            throw new BadRequestException("No tienes permiso para consultar esta reserva");
        }
        return ResponseEntity.ok(dto);
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<ReservaDetalleDTO>> listarPorUsuario(@PathVariable Long usuarioId, Authentication authentication) {
        Usuario usuario = usuarioService.obtenerEntidadPorId(usuarioId);
        if (!esAdmin(authentication) && !usuario.getEmail().equalsIgnoreCase(authentication.getName())) {
            throw new BadRequestException("Solo puedes consultar tus propias reservas");
        }
        return ResponseEntity.ok(reservaService.listarPorUsuario(usuarioId));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/escuela/{escuelaId}")
    public ResponseEntity<List<ReservaDetalleDTO>> listarPorEscuela(@PathVariable Long escuelaId) {
        return ResponseEntity.ok(reservaService.listarPorEscuela(escuelaId));
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @PutMapping("/{id}/cancelar")
    public ResponseEntity<ReservaDetalleDTO> cancelar(@PathVariable Long id, Authentication authentication) {
        return ResponseEntity.ok(reservaService.cancelar(id, authentication.getName(), esAdmin(authentication)));
    }

    private boolean esAdmin(Authentication authentication) {
        return authentication.getAuthorities().stream().anyMatch(a -> "ROLE_ADMIN".equals(a.getAuthority()));
    }
}
