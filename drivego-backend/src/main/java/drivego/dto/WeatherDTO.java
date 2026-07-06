package drivego.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WeatherDTO {
    private Double temperatura;
    private Double viento;
    private String descripcion;
    private String fuente;
}
