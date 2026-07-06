import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatTableModule } from '@angular/material/table';
import { MatIconModule } from '@angular/material/icon';
import { Escuela } from '../../model/escuela';
import { EscuelaService } from '../../services/escuela-service';
import { ExternalService } from '../../services/external-service';
import { AuthService } from '../../services/auth-service';
import { Weather } from '../../model/external';

@Component({
  selector: 'app-escuela-listar-component',
  imports: [CommonModule, FormsModule, RouterLink, MatButtonModule, MatCardModule, MatFormFieldModule, MatInputModule, MatTableModule, MatIconModule],
  templateUrl: './escuela-listar-component.html',
  styleUrl: './escuela-listar-component.css'
})
export class EscuelaListarComponent implements OnInit {
  private escuelaService = inject(EscuelaService);
  private externalService = inject(ExternalService);
  private router = inject(Router);
  auth = inject(AuthService);

  escuelas: Escuela[] = [];
  ciudad = '';
  nombre = '';
  loading = false;
  weatherBySchool: Record<number, Weather> = {};
  displayedColumns = ['nombre', 'ubicacion', 'precio', 'calificacion', 'acciones'];

  ngOnInit(): void { this.listar(); }

  listar(): void {
    this.loading = true;
    this.escuelaService.listar(this.ciudad, this.nombre).subscribe({
      next: data => this.escuelas = data,
      error: () => alert('No se pudieron cargar las escuelas'),
      complete: () => this.loading = false
    });
  }

  limpiar(): void { this.ciudad = ''; this.nombre = ''; this.listar(); }

  reservar(escuela: Escuela): void {
    if (!this.auth.isAuthenticated()) this.router.navigate(['/login']);
    else this.router.navigate(['/reservar', escuela.idEscuela]);
  }

  consultarClima(escuela: Escuela): void {
    if (!escuela.idEscuela || escuela.latitud == null || escuela.longitud == null) return;
    this.externalService.weather(escuela.latitud, escuela.longitud).subscribe({
      next: weather => this.weatherBySchool[escuela.idEscuela!] = weather,
      error: () => alert('No se pudo consultar el clima externo')
    });
  }

  eliminar(escuela: Escuela): void {
    if (!escuela.idEscuela || !confirm(`¿Eliminar ${escuela.nombre}?`)) return;
    this.escuelaService.eliminar(escuela.idEscuela).subscribe({ next: () => this.listar() });
  }
}
