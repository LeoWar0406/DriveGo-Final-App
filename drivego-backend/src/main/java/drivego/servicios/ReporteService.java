package drivego.servicios;

import drivego.dto.DashboardResumenDTO;
import drivego.dto.ReporteEscuelaDTO;
import drivego.dto.ReporteItemDTO;
import drivego.dto.ReservaDetalleDTO;
import drivego.entidades.Escuela;
import drivego.entidades.Reserva;
import drivego.interfaces.IReporteService;
import drivego.repositorios.EscuelaRepository;
import drivego.repositorios.ReservaRepository;
import drivego.repositorios.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReporteService implements IReporteService {

    private final UsuarioRepository usuarioRepository;
    private final EscuelaRepository escuelaRepository;
    private final ReservaRepository reservaRepository;

    public ReporteService(UsuarioRepository usuarioRepository, EscuelaRepository escuelaRepository, ReservaRepository reservaRepository) {
        this.usuarioRepository = usuarioRepository;
        this.escuelaRepository = escuelaRepository;
        this.reservaRepository = reservaRepository;
    }

    @Override
    public DashboardResumenDTO resumen() {
        List<Reserva> reservas = reservaRepository.findAll();
        long pendientes = reservas.stream().filter(r -> "PENDIENTE".equalsIgnoreCase(r.getEstado())).count();
        long canceladas = reservas.stream().filter(r -> "CANCELADA".equalsIgnoreCase(r.getEstado())).count();
        long confirmadas = reservas.stream().filter(r -> "CONFIRMADA".equalsIgnoreCase(r.getEstado())).count();
        double ingresos = reservas.stream()
                .filter(r -> !"CANCELADA".equalsIgnoreCase(r.getEstado()))
                .mapToDouble(r -> r.getEscuela().getPrecio() == null ? 0 : r.getEscuela().getPrecio())
                .sum();
        double precioPromedio = escuelaRepository.findAll().stream()
                .mapToDouble(e -> e.getPrecio() == null ? 0 : e.getPrecio())
                .average().orElse(0);
        return new DashboardResumenDTO(
                usuarioRepository.count(),
                escuelaRepository.count(),
                (long) reservas.size(),
                pendientes,
                canceladas,
                confirmadas,
                ingresos,
                precioPromedio
        );
    }

    @Override
    public List<ReporteItemDTO> reservasPorEstado() {
        return reservaRepository.findAll().stream()
                .collect(Collectors.groupingBy(Reserva::getEstado, Collectors.counting()))
                .entrySet().stream()
                .map(e -> new ReporteItemDTO(e.getKey(), e.getValue()))
                .sorted(Comparator.comparing(ReporteItemDTO::getEtiqueta))
                .collect(Collectors.toList());
    }

    @Override
    public List<ReporteItemDTO> reservasPorCiudad() {
        return reservaRepository.findAll().stream()
                .collect(Collectors.groupingBy(r -> r.getEscuela().getCiudad(), Collectors.counting()))
                .entrySet().stream()
                .map(e -> new ReporteItemDTO(e.getKey(), e.getValue()))
                .sorted((a, b) -> Long.compare(b.getCantidad(), a.getCantidad()))
                .collect(Collectors.toList());
    }

    @Override
    public List<ReporteEscuelaDTO> reservasPorEscuela() {
        Map<Escuela, List<Reserva>> agrupado = reservaRepository.findAll().stream()
                .collect(Collectors.groupingBy(Reserva::getEscuela));
        return agrupado.entrySet().stream()
                .map(e -> new ReporteEscuelaDTO(
                        e.getKey().getIdEscuela(),
                        e.getKey().getNombre(),
                        e.getKey().getCiudad(),
                        (long) e.getValue().size(),
                        e.getValue().stream()
                                .filter(r -> !"CANCELADA".equalsIgnoreCase(r.getEstado()))
                                .mapToDouble(r -> r.getEscuela().getPrecio() == null ? 0 : r.getEscuela().getPrecio())
                                .sum()
                ))
                .sorted((a, b) -> Long.compare(b.getTotalReservas(), a.getTotalReservas()))
                .collect(Collectors.toList());
    }

    @Override
    public List<ReservaDetalleDTO> proximasReservas() {
        return reservaRepository.findAll().stream()
                .filter(r -> !"CANCELADA".equalsIgnoreCase(r.getEstado()))
                .filter(r -> !r.getFecha().isBefore(LocalDate.now()))
                .sorted(Comparator.comparing(Reserva::getFecha).thenComparing(Reserva::getHora))
                .limit(8)
                .map(r -> new ReservaDetalleDTO(
                        r.getIdReserva(),
                        r.getUsuario().getIdUsuario(),
                        r.getUsuario().getNombre(),
                        r.getUsuario().getEmail(),
                        r.getEscuela().getIdEscuela(),
                        r.getEscuela().getNombre(),
                        r.getEscuela().getCiudad(),
                        r.getEscuela().getDistrito(),
                        r.getEscuela().getPrecio(),
                        r.getFecha(),
                        r.getHora(),
                        r.getEstado()
                ))
                .collect(Collectors.toList());
    }
}
