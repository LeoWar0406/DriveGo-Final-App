package drivego.controller;

import drivego.config.ApiRoutes;
import drivego.dto.RoleDTO;
import drivego.entidades.Role;
import drivego.interfaces.IRoleService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiRoutes.ROLES)
@CrossOrigin("*")
@PreAuthorize("hasRole('ADMIN')")
public class RoleController {

    private final IRoleService roleService;

    public RoleController(IRoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping
    public ResponseEntity<Role> registrar(@Valid @RequestBody RoleDTO roleDTO) {
        return ResponseEntity.ok(roleService.registrar(roleDTO));
    }

    @GetMapping
    public ResponseEntity<List<RoleDTO>> listar() {
        return ResponseEntity.ok(roleService.listar());
    }

    @PostMapping("/asignar/{usuarioId}/{roleId}")
    public ResponseEntity<String> asignarRol(@PathVariable Long usuarioId, @PathVariable Long roleId) {
        roleService.asignarRolAUsuario(usuarioId, roleId);
        return ResponseEntity.ok("Rol asignado correctamente");
    }
}
