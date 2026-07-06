package drivego.dto;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JwtResponseDTO {

    private String token;
    private String tipo = "Bearer";
    private Long idUsuario;
    private String nombre;
    private String email;
    private List<String> roles;
}
