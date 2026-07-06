package drivego.interfaces;

import drivego.dto.DashboardResumenDTO;
import drivego.dto.ReporteEscuelaDTO;
import drivego.dto.ReporteItemDTO;
import drivego.dto.ReservaDetalleDTO;

import java.util.List;

public interface IReporteService {
    DashboardResumenDTO resumen();
    List<ReporteItemDTO> reservasPorEstado();
    List<ReporteItemDTO> reservasPorCiudad();
    List<ReporteEscuelaDTO> reservasPorEscuela();
    List<ReservaDetalleDTO> proximasReservas();
}
