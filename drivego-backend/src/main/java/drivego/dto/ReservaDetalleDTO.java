package drivego.dto;

import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservaDetalleDTO {
    private Long idReserva;
    private Long usuarioId;
    private String usuarioNombre;
    private String usuarioEmail;
    private Long escuelaId;
    private String escuelaNombre;
    private String ciudad;
    private String distrito;
    private Double precio;
    private LocalDate fecha;
    private LocalTime hora;
    private String estado;
}
