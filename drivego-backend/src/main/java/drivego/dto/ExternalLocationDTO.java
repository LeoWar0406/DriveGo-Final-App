package drivego.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExternalLocationDTO {
    private String displayName;
    private Double latitud;
    private Double longitud;
    private String fuente;
}
