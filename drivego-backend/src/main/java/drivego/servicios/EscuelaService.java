package drivego.servicios;

import drivego.dto.EscuelaDTO;
import drivego.entidades.Escuela;
import drivego.excepciones.ResourceNotFoundException;
import drivego.interfaces.IEscuelaService;
import drivego.repositorios.EscuelaRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class EscuelaService implements IEscuelaService {

    private final EscuelaRepository escuelaRepository;

    public EscuelaService(EscuelaRepository escuelaRepository) {
        this.escuelaRepository = escuelaRepository;
    }

    @Override
    public Escuela registrar(EscuelaDTO escuelaDTO) {
        log.info("Registrando escuela: {}", escuelaDTO.getNombre());
        Escuela escuela = new Escuela();
        aplicarDatos(escuela, escuelaDTO);
        return escuelaRepository.save(escuela);
    }

    @Override
    public List<EscuelaDTO> listar(String ciudad, String nombre) {
        log.info("Listando escuelas. ciudad={}, nombre={}", ciudad, nombre);
        List<Escuela> escuelas;
        if (ciudad != null && !ciudad.isBlank()) {
            escuelas = escuelaRepository.findByCiudadIgnoreCase(ciudad.trim());
        } else if (nombre != null && !nombre.isBlank()) {
            escuelas = escuelaRepository.findByNombreContainingIgnoreCase(nombre.trim());
        } else {
            escuelas = escuelaRepository.findAll();
        }
        return escuelas.stream().map(this::convertirADTO).collect(Collectors.toList());
    }

    @Override
    public EscuelaDTO obtenerPorId(Long id) {
        return convertirADTO(obtenerEntidadPorId(id));
    }

    @Override
    public Escuela actualizar(Long id, EscuelaDTO escuelaDTO) {
        log.info("Actualizando escuela ID: {}", id);
        Escuela escuela = obtenerEntidadPorId(id);
        aplicarDatos(escuela, escuelaDTO);
        return escuelaRepository.save(escuela);
    }

    @Override
    public void eliminar(Long id) {
        log.info("Eliminando escuela ID: {}", id);
        Escuela escuela = obtenerEntidadPorId(id);
        escuelaRepository.delete(escuela);
    }

    @Override
    public Escuela obtenerEntidadPorId(Long id) {
        return escuelaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Escuela no encontrada con ID: " + id));
    }

    private void aplicarDatos(Escuela escuela, EscuelaDTO dto) {
        escuela.setNombre(dto.getNombre());
        escuela.setCiudad(dto.getCiudad());
        escuela.setDistrito(dto.getDistrito());
        escuela.setDireccion(dto.getDireccion());
        escuela.setTelefono(dto.getTelefono());
        escuela.setPrecio(dto.getPrecio());
        escuela.setDescripcion(dto.getDescripcion());
        escuela.setLatitud(dto.getLatitud());
        escuela.setLongitud(dto.getLongitud());
        escuela.setCalificacionPromedio(dto.getCalificacionPromedio() != null ? dto.getCalificacionPromedio() : 4.5);
        escuela.setActiva(dto.getActiva() != null ? dto.getActiva() : true);
    }

    private EscuelaDTO convertirADTO(Escuela escuela) {
        return new EscuelaDTO(
                escuela.getIdEscuela(),
                escuela.getNombre(),
                escuela.getCiudad(),
                escuela.getDistrito(),
                escuela.getDireccion(),
                escuela.getTelefono(),
                escuela.getPrecio(),
                escuela.getDescripcion(),
                escuela.getLatitud(),
                escuela.getLongitud(),
                escuela.getCalificacionPromedio(),
                escuela.getActiva()
        );
    }
}
