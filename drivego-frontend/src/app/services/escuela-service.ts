import { inject, Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Escuela } from '../model/escuela';

@Injectable({ providedIn: 'root' })
export class EscuelaService {
  private http = inject(HttpClient);
  private url = `${environment.apiURL}/escuelas`;

  listar(ciudad?: string, nombre?: string): Observable<Escuela[]> {
    let params = new HttpParams();
    if (ciudad) params = params.set('ciudad', ciudad);
    if (nombre) params = params.set('nombre', nombre);
    return this.http.get<Escuela[]>(this.url, { params });
  }

  obtener(id: number): Observable<Escuela> {
    return this.http.get<Escuela>(`${this.url}/${id}`);
  }

  registrar(escuela: Escuela): Observable<Escuela> {
    return this.http.post<Escuela>(this.url, escuela);
  }

  actualizar(id: number, escuela: Escuela): Observable<Escuela> {
    return this.http.put<Escuela>(`${this.url}/${id}`, escuela);
  }

  eliminar(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }
}
