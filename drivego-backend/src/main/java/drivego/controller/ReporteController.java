package drivego.controller;

import drivego.config.ApiRoutes;
import drivego.dto.DashboardResumenDTO;
import drivego.dto.ReporteEscuelaDTO;
import drivego.dto.ReporteItemDTO;
import drivego.dto.ReservaDetalleDTO;
import drivego.interfaces.IReporteService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiRoutes.REPORTES)
@CrossOrigin("*")
@PreAuthorize("hasRole('ADMIN')")
public class ReporteController {

    private final IReporteService reporteService;

    public ReporteController(IReporteService reporteService) {
        this.reporteService = reporteService;
    }

    @GetMapping("/resumen")
    public ResponseEntity<DashboardResumenDTO> resumen() {
        return ResponseEntity.ok(reporteService.resumen());
    }

    @GetMapping("/reservas-por-estado")
    public ResponseEntity<List<ReporteItemDTO>> reservasPorEstado() {
        return ResponseEntity.ok(reporteService.reservasPorEstado());
    }

    @GetMapping("/reservas-por-ciudad")
    public ResponseEntity<List<ReporteItemDTO>> reservasPorCiudad() {
        return ResponseEntity.ok(reporteService.reservasPorCiudad());
    }

    @GetMapping("/reservas-por-escuela")
    public ResponseEntity<List<ReporteEscuelaDTO>> reservasPorEscuela() {
        return ResponseEntity.ok(reporteService.reservasPorEscuela());
    }

    @GetMapping("/proximas-reservas")
    public ResponseEntity<List<ReservaDetalleDTO>> proximasReservas() {
        return ResponseEntity.ok(reporteService.proximasReservas());
    }
}
