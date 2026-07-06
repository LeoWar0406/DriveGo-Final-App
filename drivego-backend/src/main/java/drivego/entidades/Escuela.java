package drivego.entidades;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "escuelas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Escuela {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEscuela;

    @Column(nullable = false, length = 120)
    private String nombre;

    @Column(nullable = false, length = 80)
    private String ciudad;

    @Column(length = 80)
    private String distrito;

    @Column(length = 180)
    private String direccion;

    @Column(length = 30)
    private String telefono;

    @Column(nullable = false)
    private Double precio;

    @Column(length = 500)
    private String descripcion;

    private Double latitud;

    private Double longitud;

    private Double calificacionPromedio = 4.5;

    private Boolean activa = true;
}
