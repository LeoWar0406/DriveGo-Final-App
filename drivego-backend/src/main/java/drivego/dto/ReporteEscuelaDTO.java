package drivego.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReporteEscuelaDTO {
    private Long escuelaId;
    private String escuelaNombre;
    private String ciudad;
    private Long totalReservas;
    private Double ingresosEstimados;
}
