import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { DashboardResumen, ReporteEscuela, ReporteItem } from '../model/reporte';
import { Reserva } from '../model/reserva';

@Injectable({ providedIn: 'root' })
export class ReporteService {
  private http = inject(HttpClient);
  private url = `${environment.apiURL}/reportes`;

  resumen(): Observable<DashboardResumen> { return this.http.get<DashboardResumen>(`${this.url}/resumen`); }
  porEstado(): Observable<ReporteItem[]> { return this.http.get<ReporteItem[]>(`${this.url}/reservas-por-estado`); }
  porCiudad(): Observable<ReporteItem[]> { return this.http.get<ReporteItem[]>(`${this.url}/reservas-por-ciudad`); }
  porEscuela(): Observable<ReporteEscuela[]> { return this.http.get<ReporteEscuela[]>(`${this.url}/reservas-por-escuela`); }
  proximas(): Observable<Reserva[]> { return this.http.get<Reserva[]>(`${this.url}/proximas-reservas`); }
}
