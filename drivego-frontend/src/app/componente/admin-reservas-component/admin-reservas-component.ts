import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatTableModule } from '@angular/material/table';
import { Reserva } from '../../model/reserva';
import { ReservaService } from '../../services/reserva-service';

@Component({
  selector: 'app-admin-reservas-component',
  imports: [CommonModule, MatButtonModule, MatCardModule, MatTableModule],
  templateUrl: './admin-reservas-component.html',
  styleUrl: './admin-reservas-component.css'
})
export class AdminReservasComponent implements OnInit {
  private reservaService = inject(ReservaService);
  reservas: Reserva[] = [];
  displayedColumns = ['usuario', 'escuela', 'fecha', 'precio', 'estado', 'acciones'];
  ngOnInit(): void { this.cargar(); }
  cargar(): void { this.reservaService.listarTodas().subscribe(data => this.reservas = data); }
  cancelar(reserva: Reserva): void {
    if (!reserva.idReserva || !confirm('¿Cancelar reserva como administrador?')) return;
    this.reservaService.cancelar(reserva.idReserva).subscribe({ next: () => this.cargar() });
  }
  statusClass(estado?: string): string { return `status status-${(estado || '').toLowerCase()}`; }
}
