package drivego.repositorios;

import drivego.entidades.Escuela;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EscuelaRepository extends JpaRepository<Escuela, Long> {
    List<Escuela> findByCiudadIgnoreCase(String ciudad);
    List<Escuela> findByDistritoContainingIgnoreCase(String distrito);
    List<Escuela> findByNombreContainingIgnoreCase(String nombre);
    List<Escuela> findByActivaTrue();
}
