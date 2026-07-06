package drivego.interfaces;

import drivego.dto.EscuelaDTO;
import drivego.entidades.Escuela;
import java.util.List;

public interface IEscuelaService {

    Escuela registrar(EscuelaDTO escuelaDTO);

    List<EscuelaDTO> listar(String ciudad, String nombre);

    EscuelaDTO obtenerPorId(Long id);

    Escuela actualizar(Long id, EscuelaDTO escuelaDTO);

    void eliminar(Long id);

    Escuela obtenerEntidadPorId(Long id);
}
