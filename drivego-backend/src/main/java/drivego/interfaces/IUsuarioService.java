package drivego.interfaces;

import drivego.dto.LoginDTO;
import drivego.dto.RegisterDTO;
import drivego.dto.UsuarioDTO;
import drivego.entidades.Usuario;
import java.util.List;

public interface IUsuarioService {
    Usuario registrar(RegisterDTO registerDTO);
    Usuario autenticar(LoginDTO loginDTO);
    List<UsuarioDTO> listar();
    UsuarioDTO obtenerPorId(Long id);
    UsuarioDTO obtenerPorEmail(String email);
    Usuario obtenerEntidadPorId(Long id);
}
