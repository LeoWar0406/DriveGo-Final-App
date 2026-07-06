import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { Observable, tap } from 'rxjs';
import { environment } from '../../environments/environment';
import { LoginRequest } from '../model/login-request';
import { LoginResponse } from '../model/login-response';
import { RegisterRequest } from '../model/register-request';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private http = inject(HttpClient);
  private router = inject(Router);
  private url = `${environment.apiURL}/auth`;

  login(request: LoginRequest): Observable<LoginResponse> {
    return this.http.post<LoginResponse>(`${this.url}/login`, request).pipe(
      tap(response => this.saveSession(response))
    );
  }

  register(request: RegisterRequest): Observable<LoginResponse> {
    return this.http.post<LoginResponse>(`${this.url}/register`, request).pipe(
      tap(response => this.saveSession(response))
    );
  }

  saveSession(response: LoginResponse): void {
    localStorage.setItem('token', response.token);
    localStorage.setItem('idUsuario', String(response.idUsuario));
    localStorage.setItem('nombre', response.nombre);
    localStorage.setItem('email', response.email);
    localStorage.setItem('roles', JSON.stringify(response.roles || []));
  }

  getToken(): string | null { return localStorage.getItem('token'); }
  getUserId(): number { return Number(localStorage.getItem('idUsuario') || 0); }
  getNombre(): string { return localStorage.getItem('nombre') || 'Usuario'; }
  getEmail(): string { return localStorage.getItem('email') || ''; }
  getRoles(): string[] {
    try { return JSON.parse(localStorage.getItem('roles') || '[]'); }
    catch { return []; }
  }
  isAuthenticated(): boolean { return !!this.getToken(); }
  isAdmin(): boolean { return this.getRoles().includes('ROLE_ADMIN'); }
  isUser(): boolean { return this.getRoles().includes('ROLE_USER'); }

  logout(): void {
    localStorage.clear();
    this.router.navigate(['/login']);
  }
}
