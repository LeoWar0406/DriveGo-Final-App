package drivego.interfaces;

import drivego.dto.ExternalLocationDTO;
import drivego.dto.WeatherDTO;

public interface IExternalService {
    ExternalLocationDTO geocodificar(String direccion, String ciudad);
    WeatherDTO clima(Double latitud, Double longitud);
}
