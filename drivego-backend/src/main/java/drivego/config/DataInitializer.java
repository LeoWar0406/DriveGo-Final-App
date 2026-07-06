package drivego.config;

import drivego.entidades.Escuela;
import drivego.entidades.Reserva;
import drivego.entidades.Role;
import drivego.entidades.Usuario;
import drivego.repositorios.EscuelaRepository;
import drivego.repositorios.ReservaRepository;
import drivego.repositorios.RoleRepository;
import drivego.repositorios.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(RoleRepository roleRepository,
                                      UsuarioRepository usuarioRepository,
                                      EscuelaRepository escuelaRepository,
                                      ReservaRepository reservaRepository,
                                      PasswordEncoder passwordEncoder) {
        return args -> {
            Role adminRole = roleRepository.findByNombre("ROLE_ADMIN")
                    .orElseGet(() -> roleRepository.save(new Role(null, "ROLE_ADMIN")));
            Role userRole = roleRepository.findByNombre("ROLE_USER")
                    .orElseGet(() -> roleRepository.save(new Role(null, "ROLE_USER")));

            Usuario admin = usuarioRepository.findByEmail("admin@drivego.com").orElseGet(() -> {
                Usuario nuevo = new Usuario();
                nuevo.setNombre("Administrador DriveGo");
                nuevo.setEmail("admin@drivego.com");
                nuevo.setPassword(passwordEncoder.encode("123456"));
                Set<Role> roles = new HashSet<>();
                roles.add(adminRole);
                roles.add(userRole);
                nuevo.setRoles(roles);
                return usuarioRepository.save(nuevo);
            });

            Usuario usuarioDemo = usuarioRepository.findByEmail("leo@gmail.com").orElseGet(() -> {
                Usuario nuevo = new Usuario();
                nuevo.setNombre("Leonardo Guerra");
                nuevo.setEmail("leo@gmail.com");
                nuevo.setPassword(passwordEncoder.encode("123456"));
                Set<Role> roles = new HashSet<>();
                roles.add(userRole);
                nuevo.setRoles(roles);
                return usuarioRepository.save(nuevo);
            });

            if (escuelaRepository.count() == 0) {
                escuelaRepository.save(crearEscuela("DriveGo Academy Lima", "Lima", "San Miguel", "Av. La Marina 2355", "+51 999 111 222", 320.0, "Clases para principiantes con instructores certificados y rutas progresivas.", -12.0779, -77.0924, 4.8));
                escuelaRepository.save(crearEscuela("Auto Escuela Segura", "Lima", "Los Olivos", "Av. Universitaria 5150", "+51 999 222 333", 280.0, "Paquetes económicos, horarios flexibles y preparación para examen de manejo.", -11.9617, -77.0747, 4.6));
                escuelaRepository.save(crearEscuela("Ruta Fácil Driving School", "Lima", "Miraflores", "Av. Arequipa 5095", "+51 999 333 444", 390.0, "Programa premium con simulación de rutas reales y acompañamiento personalizado.", -12.1211, -77.0297, 4.9));
                escuelaRepository.save(crearEscuela("Volante Pro", "Arequipa", "Cercado", "Calle Mercaderes 201", "+51 999 444 555", 260.0, "Escuela enfocada en seguridad vial y dominio básico del vehículo.", -16.3989, -71.5369, 4.5));
                escuelaRepository.save(crearEscuela("Manejo Express Norte", "Trujillo", "Víctor Larco", "Av. Larco 1200", "+51 999 555 666", 300.0, "Cursos intensivos de fin de semana para estudiantes y trabajadores.", -8.1270, -79.0433, 4.7));
            }

            if (reservaRepository.count() == 0 && escuelaRepository.count() > 0) {
                Escuela escuela1 = escuelaRepository.findAll().get(0);
                Escuela escuela2 = escuelaRepository.findAll().get(1);
                reservaRepository.save(crearReserva(usuarioDemo, escuela1, LocalDate.now().plusDays(2), LocalTime.of(9, 0), "PENDIENTE"));
                reservaRepository.save(crearReserva(usuarioDemo, escuela2, LocalDate.now().plusDays(5), LocalTime.of(15, 30), "PENDIENTE"));
                reservaRepository.save(crearReserva(admin, escuela1, LocalDate.now().plusDays(1), LocalTime.of(11, 0), "CONFIRMADA"));
            }
        };
    }

    private Escuela crearEscuela(String nombre, String ciudad, String distrito, String direccion, String telefono,
                                 Double precio, String descripcion, Double latitud, Double longitud, Double calificacion) {
        Escuela escuela = new Escuela();
        escuela.setNombre(nombre);
        escuela.setCiudad(ciudad);
        escuela.setDistrito(distrito);
        escuela.setDireccion(direccion);
        escuela.setTelefono(telefono);
        escuela.setPrecio(precio);
        escuela.setDescripcion(descripcion);
        escuela.setLatitud(latitud);
        escuela.setLongitud(longitud);
        escuela.setCalificacionPromedio(calificacion);
        escuela.setActiva(true);
        return escuela;
    }

    private Reserva crearReserva(Usuario usuario, Escuela escuela, LocalDate fecha, LocalTime hora, String estado) {
        Reserva reserva = new Reserva();
        reserva.setUsuario(usuario);
        reserva.setEscuela(escuela);
        reserva.setFecha(fecha);
        reserva.setHora(hora);
        reserva.setEstado(estado);
        return reserva;
    }
}
