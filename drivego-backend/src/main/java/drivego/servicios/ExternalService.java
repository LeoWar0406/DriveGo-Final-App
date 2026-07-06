package drivego.servicios;

import drivego.dto.ExternalLocationDTO;
import drivego.dto.WeatherDTO;
import drivego.interfaces.IExternalService;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.Map;

@Service
public class ExternalService implements IExternalService {

    private final RestTemplate restTemplate;

    public ExternalService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public ExternalLocationDTO geocodificar(String direccion, String ciudad) {
        String query = ((direccion == null ? "" : direccion) + " " + (ciudad == null ? "" : ciudad) + " Peru").trim();
        String url = UriComponentsBuilder
                .fromHttpUrl("https://nominatim.openstreetmap.org/search")
                .queryParam("q", query)
                .queryParam("format", "json")
                .queryParam("limit", "1")
                .build()
                .toUriString();

        HttpHeaders headers = new HttpHeaders();
        headers.set("User-Agent", "DriveGo-Academic-Project/1.0");
        ResponseEntity<List> response = restTemplate.exchange(url, HttpMethod.GET, new HttpEntity<>(headers), List.class);
        List<?> resultados = response.getBody();
        if (resultados == null || resultados.isEmpty() || !(resultados.get(0) instanceof Map<?, ?> item)) {
            return new ExternalLocationDTO("Ubicación no encontrada", null, null, "OpenStreetMap Nominatim");
        }
        Double lat = Double.valueOf(item.get("lat").toString());
        Double lon = Double.valueOf(item.get("lon").toString());
        String display = item.get("display_name") == null ? query : item.get("display_name").toString();
        return new ExternalLocationDTO(display, lat, lon, "OpenStreetMap Nominatim");
    }

    @Override
    public WeatherDTO clima(Double latitud, Double longitud) {
        if (latitud == null || longitud == null) {
            return new WeatherDTO(null, null, "No hay coordenadas para consultar clima", "Open-Meteo");
        }
        String url = UriComponentsBuilder
                .fromHttpUrl("https://api.open-meteo.com/v1/forecast")
                .queryParam("latitude", latitud)
                .queryParam("longitude", longitud)
                .queryParam("current_weather", "true")
                .build()
                .toUriString();
        Map<?, ?> response = restTemplate.getForObject(url, Map.class);
        if (response == null || !(response.get("current_weather") instanceof Map<?, ?> current)) {
            return new WeatherDTO(null, null, "Clima no disponible", "Open-Meteo");
        }
        Double temp = current.get("temperature") == null ? null : Double.valueOf(current.get("temperature").toString());
        Double wind = current.get("windspeed") == null ? null : Double.valueOf(current.get("windspeed").toString());
        return new WeatherDTO(temp, wind, "Condiciones actuales para planificar una clase práctica", "Open-Meteo Forecast API");
    }
}
