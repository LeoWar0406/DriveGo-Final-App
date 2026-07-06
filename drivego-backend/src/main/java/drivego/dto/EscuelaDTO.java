package drivego.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EscuelaDTO {

    private Long idEscuela;

    @NotBlank(message = "El nombre de la escuela es obligatorio")
    @Size(min = 3, max = 120, message = "El nombre debe tener entre 3 y 120 caracteres")
    private String nombre;

    @NotBlank(message = "La ciudad es obligatoria")
    @Size(min = 3, max = 80, message = "La ciudad debe tener entre 3 y 80 caracteres")
    private String ciudad;

    @Size(max = 80, message = "El distrito no debe superar los 80 caracteres")
    private String distrito;

    @Size(max = 180, message = "La dirección no debe superar los 180 caracteres")
    private String direccion;

    @Size(max = 30, message = "El teléfono no debe superar los 30 caracteres")
    private String telefono;

    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser mayor a cero")
    private Double precio;

    @Size(max = 500, message = "La descripción no debe superar los 500 caracteres")
    private String descripcion;

    private Double latitud;
    private Double longitud;

    @DecimalMin(value = "0.0", message = "La calificación no puede ser negativa")
    @DecimalMax(value = "5.0", message = "La calificación máxima es 5")
    private Double calificacionPromedio;

    private Boolean activa;
}
