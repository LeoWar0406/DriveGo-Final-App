package drivego.interfaces;

import drivego.dto.RoleDTO;
import drivego.entidades.Role;
import java.util.List;

public interface IRoleService {

    Role registrar(RoleDTO roleDTO);

    List<RoleDTO> listar();

    Role obtenerEntidadPorId(Long id);

    void asignarRolAUsuario(Long usuarioId, Long roleId);
}
