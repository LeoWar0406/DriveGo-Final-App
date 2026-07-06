import { inject, Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { ExternalLocation, Weather } from '../model/external';

@Injectable({ providedIn: 'root' })
export class ExternalService {
  private http = inject(HttpClient);
  private url = `${environment.apiURL}/external`;

  geocode(direccion: string, ciudad?: string): Observable<ExternalLocation> {
    let params = new HttpParams().set('direccion', direccion || 'Lima');
    if (ciudad) params = params.set('ciudad', ciudad);
    return this.http.get<ExternalLocation>(`${this.url}/geocode`, { params });
  }

  weather(latitud: number, longitud: number): Observable<Weather> {
    const params = new HttpParams().set('latitud', latitud).set('longitud', longitud);
    return this.http.get<Weather>(`${this.url}/weather`, { params });
  }
}
