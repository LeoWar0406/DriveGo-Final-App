package drivego.repositorios;

import drivego.entidades.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    List<Reserva> findByUsuarioIdUsuario(Long usuarioId);

    List<Reserva> findByEscuelaIdEscuela(Long escuelaId);

    List<Reserva> findByEstadoIgnoreCase(String estado);
}
