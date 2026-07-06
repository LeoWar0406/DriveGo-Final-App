package drivego.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoleDTO {

    private Long idRole;

    @NotBlank(message = "El nombre del rol es obligatorio")
    private String nombre;
}
