package drivego.controller;

import drivego.config.ApiRoutes;
import drivego.dto.JwtResponseDTO;
import drivego.dto.LoginDTO;
import drivego.dto.RegisterDTO;
import drivego.entidades.Role;
import drivego.entidades.Usuario;
import drivego.interfaces.IUsuarioService;
import drivego.security.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(ApiRoutes.AUTH)
@CrossOrigin("*")
public class AuthController {

    private final IUsuarioService usuarioService;
    private final JwtUtil jwtUtil;

    public AuthController(IUsuarioService usuarioService, JwtUtil jwtUtil) {
        this.usuarioService = usuarioService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<JwtResponseDTO> register(@Valid @RequestBody RegisterDTO registerDTO) {
        Usuario usuario = usuarioService.registrar(registerDTO);
        return ResponseEntity.ok(crearRespuesta(usuario));
    }

    @PostMapping("/login")
    public ResponseEntity<JwtResponseDTO> login(@Valid @RequestBody LoginDTO loginDTO) {
        Usuario usuario = usuarioService.autenticar(loginDTO);
        return ResponseEntity.ok(crearRespuesta(usuario));
    }

    private JwtResponseDTO crearRespuesta(Usuario usuario) {
        List<String> roles = usuario.getRoles().stream().map(Role::getNombre).collect(Collectors.toList());
        return new JwtResponseDTO(
                jwtUtil.generarToken(usuario),
                "Bearer",
                usuario.getIdUsuario(),
                usuario.getNombre(),
                usuario.getEmail(),
                roles
        );
    }
}
