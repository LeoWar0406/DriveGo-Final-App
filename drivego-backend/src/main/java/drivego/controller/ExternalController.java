package drivego.controller;

import drivego.config.ApiRoutes;
import drivego.dto.ExternalLocationDTO;
import drivego.dto.WeatherDTO;
import drivego.interfaces.IExternalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiRoutes.EXTERNAL)
@CrossOrigin("*")
public class ExternalController {

    private final IExternalService externalService;

    public ExternalController(IExternalService externalService) {
        this.externalService = externalService;
    }

    @GetMapping("/geocode")
    public ResponseEntity<ExternalLocationDTO> geocodificar(@RequestParam String direccion,
                                                            @RequestParam(required = false) String ciudad) {
        return ResponseEntity.ok(externalService.geocodificar(direccion, ciudad));
    }

    @GetMapping("/weather")
    public ResponseEntity<WeatherDTO> clima(@RequestParam Double latitud, @RequestParam Double longitud) {
        return ResponseEntity.ok(externalService.clima(latitud, longitud));
    }
}
