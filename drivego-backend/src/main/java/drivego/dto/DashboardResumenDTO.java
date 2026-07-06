package drivego.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DashboardResumenDTO {
    private Long totalUsuarios;
    private Long totalEscuelas;
    private Long totalReservas;
    private Long reservasPendientes;
    private Long reservasCanceladas;
    private Long reservasConfirmadas;
    private Double ingresosEstimados;
    private Double precioPromedioEscuela;
}
