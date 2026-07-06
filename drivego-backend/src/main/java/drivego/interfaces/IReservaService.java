package drivego.interfaces;

import drivego.dto.ReservaDTO;
import drivego.dto.ReservaDetalleDTO;
import drivego.entidades.Reserva;
import java.util.List;

public interface IReservaService {
    ReservaDetalleDTO registrarParaUsuario(ReservaDTO reservaDTO, String emailUsuario);
    List<ReservaDetalleDTO> listar();
    ReservaDetalleDTO obtenerPorId(Long id);
    List<ReservaDetalleDTO> listarPorUsuario(Long usuarioId);
    List<ReservaDetalleDTO> listarPorUsuarioEmail(String emailUsuario);
    List<ReservaDetalleDTO> listarPorEscuela(Long escuelaId);
    ReservaDetalleDTO cancelar(Long id, String emailUsuario, boolean admin);
    Reserva obtenerEntidadPorId(Long id);
}
