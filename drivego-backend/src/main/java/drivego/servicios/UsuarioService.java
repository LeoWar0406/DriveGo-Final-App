package drivego.servicios;

import drivego.dto.LoginDTO;
import drivego.dto.RegisterDTO;
import drivego.dto.UsuarioDTO;
import drivego.entidades.Role;
import drivego.entidades.Usuario;
import drivego.excepciones.BadRequestException;
import drivego.excepciones.ResourceNotFoundException;
import drivego.interfaces.IUsuarioService;
import drivego.repositorios.RoleRepository;
import drivego.repositorios.UsuarioRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Slf4j
public class UsuarioService implements IUsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Usuario registrar(RegisterDTO registerDTO) {
        log.info("Registrando usuario con email: {}", registerDTO.getEmail());
        if (usuarioRepository.existsByEmail(registerDTO.getEmail())) {
            throw new BadRequestException("El correo ya está registrado");
        }
        Role rolUser = roleRepository.findByNombre("ROLE_USER")
                .orElseGet(() -> roleRepository.save(new Role(null, "ROLE_USER")));
        Set<Role> roles = new HashSet<>();
        roles.add(rolUser);
        Usuario usuario = new Usuario();
        usuario.setNombre(registerDTO.getNombre());
        usuario.setEmail(registerDTO.getEmail());
        usuario.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
        usuario.setRoles(roles);
        return usuarioRepository.save(usuario);
    }

    @Override
    public Usuario autenticar(LoginDTO loginDTO) {
        Usuario usuario = usuarioRepository.findByEmail(loginDTO.getEmail())
                .orElseThrow(() -> new BadRequestException("Credenciales incorrectas"));
        if (!passwordEncoder.matches(loginDTO.getPassword(), usuario.getPassword())) {
            throw new BadRequestException("Credenciales incorrectas");
        }
        return usuario;
    }

    @Override
    public List<UsuarioDTO> listar() {
        return usuarioRepository.findAll().stream().map(this::convertirADTO).collect(Collectors.toList());
    }

    @Override
    public UsuarioDTO obtenerPorId(Long id) {
        return convertirADTO(obtenerEntidadPorId(id));
    }

    @Override
    public UsuarioDTO obtenerPorEmail(String email) {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con email: " + email));
        return convertirADTO(usuario);
    }

    @Override
    public Usuario obtenerEntidadPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + id));
    }

    private UsuarioDTO convertirADTO(Usuario usuario) {
        Set<String> roles = usuario.getRoles().stream().map(Role::getNombre).collect(Collectors.toSet());
        return new UsuarioDTO(usuario.getIdUsuario(), usuario.getNombre(), usuario.getEmail(), roles);
    }
}
