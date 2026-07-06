package drivego.servicios;

import drivego.dto.RoleDTO;
import drivego.entidades.Role;
import drivego.entidades.Usuario;
import drivego.excepciones.BadRequestException;
import drivego.excepciones.ResourceNotFoundException;
import drivego.interfaces.IRoleService;
import drivego.repositorios.RoleRepository;
import drivego.repositorios.UsuarioRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class RoleService implements IRoleService {

    private final RoleRepository roleRepository;
    private final UsuarioRepository usuarioRepository;

    public RoleService(RoleRepository roleRepository, UsuarioRepository usuarioRepository) {
        this.roleRepository = roleRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public Role registrar(RoleDTO roleDTO) {
        String nombreRol = normalizarRol(roleDTO.getNombre());

        log.info("Registrando rol: {}", nombreRol);

        if (roleRepository.existsByNombre(nombreRol)) {
            throw new BadRequestException("El rol ya existe");
        }

        Role role = new Role();
        role.setNombre(nombreRol);

        return roleRepository.save(role);
    }

    @Override
    public List<RoleDTO> listar() {
        log.info("Listando roles");
        return roleRepository.findAll()
                .stream()
                .map(role -> new RoleDTO(role.getIdRole(), role.getNombre()))
                .collect(Collectors.toList());
    }

    @Override
    public Role obtenerEntidadPorId(Long id) {
        return roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rol no encontrado con ID: " + id));
    }

    @Override
    public void asignarRolAUsuario(Long usuarioId, Long roleId) {
        log.info("Asignando rol {} al usuario {}", roleId, usuarioId);

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + usuarioId));

        Role role = obtenerEntidadPorId(roleId);

        usuario.getRoles().add(role);

        usuarioRepository.save(usuario);
    }

    private String normalizarRol(String nombre) {
        String rol = nombre.trim().toUpperCase();

        if (!rol.startsWith("ROLE_")) {
            rol = "ROLE_" + rol;
        }

        return rol;
    }
}
