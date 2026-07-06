package drivego.servicios;

import drivego.dto.ReservaDTO;
import drivego.dto.ReservaDetalleDTO;
import drivego.entidades.Escuela;
import drivego.entidades.Reserva;
import drivego.entidades.Usuario;
import drivego.excepciones.BadRequestException;
import drivego.excepciones.ResourceNotFoundException;
import drivego.interfaces.IReservaService;
import drivego.repositorios.EscuelaRepository;
import drivego.repositorios.ReservaRepository;
import drivego.repositorios.UsuarioRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ReservaService implements IReservaService {

    private final ReservaRepository reservaRepository;
    private final UsuarioRepository usuarioRepository;
    private final EscuelaRepository escuelaRepository;

    public ReservaService(ReservaRepository reservaRepository, UsuarioRepository usuarioRepository, EscuelaRepository escuelaRepository) {
        this.reservaRepository = reservaRepository;
        this.usuarioRepository = usuarioRepository;
        this.escuelaRepository = escuelaRepository;
    }

    @Override
    public ReservaDetalleDTO registrarParaUsuario(ReservaDTO reservaDTO, String emailUsuario) {
        Usuario usuario = usuarioRepository.findByEmail(emailUsuario)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario autenticado no encontrado"));
        Escuela escuela = escuelaRepository.findById(reservaDTO.getEscuelaId())
                .orElseThrow(() -> new ResourceNotFoundException("Escuela no encontrada con ID: " + reservaDTO.getEscuelaId()));
        if (Boolean.FALSE.equals(escuela.getActiva())) {
            throw new BadRequestException("La escuela seleccionada no está activa");
        }
        Reserva reserva = new Reserva();
        reserva.setUsuario(usuario);
        reserva.setEscuela(escuela);
        reserva.setFecha(reservaDTO.getFecha());
        reserva.setHora(reservaDTO.getHora());
        reserva.setEstado("PENDIENTE");
        return convertirADetalle(reservaRepository.save(reserva));
    }

    @Override
    public List<ReservaDetalleDTO> listar() {
        return reservaRepository.findAll().stream().map(this::convertirADetalle).collect(Collectors.toList());
    }

    @Override
    public ReservaDetalleDTO obtenerPorId(Long id) {
        return convertirADetalle(obtenerEntidadPorId(id));
    }

    @Override
    public List<ReservaDetalleDTO> listarPorUsuario(Long usuarioId) {
        return reservaRepository.findByUsuarioIdUsuario(usuarioId).stream().map(this::convertirADetalle).collect(Collectors.toList());
    }

    @Override
    public List<ReservaDetalleDTO> listarPorUsuarioEmail(String emailUsuario) {
        Usuario usuario = usuarioRepository.findByEmail(emailUsuario)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario autenticado no encontrado"));
        return listarPorUsuario(usuario.getIdUsuario());
    }

    @Override
    public List<ReservaDetalleDTO> listarPorEscuela(Long escuelaId) {
        return reservaRepository.findByEscuelaIdEscuela(escuelaId).stream().map(this::convertirADetalle).collect(Collectors.toList());
    }

    @Override
    public ReservaDetalleDTO cancelar(Long id, String emailUsuario, boolean admin) {
        Reserva reserva = obtenerEntidadPorId(id);
        boolean esPropietario = reserva.getUsuario().getEmail().equalsIgnoreCase(emailUsuario);
        if (!admin && !esPropietario) {
            throw new BadRequestException("Solo puedes cancelar tus propias reservas");
        }
        if ("CANCELADA".equalsIgnoreCase(reserva.getEstado())) {
            throw new BadRequestException("La reserva ya se encuentra cancelada");
        }
        reserva.setEstado("CANCELADA");
        return convertirADetalle(reservaRepository.save(reserva));
    }

    @Override
    public Reserva obtenerEntidadPorId(Long id) {
        return reservaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reserva no encontrada con ID: " + id));
    }

    private ReservaDetalleDTO convertirADetalle(Reserva reserva) {
        return new ReservaDetalleDTO(
                reserva.getIdReserva(),
                reserva.getUsuario().getIdUsuario(),
                reserva.getUsuario().getNombre(),
                reserva.getUsuario().getEmail(),
                reserva.getEscuela().getIdEscuela(),
                reserva.getEscuela().getNombre(),
                reserva.getEscuela().getCiudad(),
                reserva.getEscuela().getDistrito(),
                reserva.getEscuela().getPrecio(),
                reserva.getFecha(),
                reserva.getHora(),
                reserva.getEstado()
        );
    }
}
