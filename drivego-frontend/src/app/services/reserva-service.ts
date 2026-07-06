import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Reserva } from '../model/reserva';

@Injectable({ providedIn: 'root' })
export class ReservaService {
  private http = inject(HttpClient);
  private url = `${environment.apiURL}/reservas`;

  crear(reserva: Reserva): Observable<Reserva> {
    return this.http.post<Reserva>(this.url, reserva);
  }

  listarTodas(): Observable<Reserva[]> {
    return this.http.get<Reserva[]>(this.url);
  }

  listarMias(): Observable<Reserva[]> {
    return this.http.get<Reserva[]>(`${this.url}/me`);
  }

  cancelar(id: number): Observable<Reserva> {
    return this.http.put<Reserva>(`${this.url}/${id}/cancelar`, {});
  }
}
