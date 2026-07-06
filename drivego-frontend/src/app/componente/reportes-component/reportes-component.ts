import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatCardModule } from '@angular/material/card';
import { MatTableModule } from '@angular/material/table';
import { DashboardResumen, ReporteEscuela, ReporteItem } from '../../model/reporte';
import { Reserva } from '../../model/reserva';
import { ReporteService } from '../../services/reporte-service';

@Component({
  selector: 'app-reportes-component',
  imports: [CommonModule, MatCardModule, MatTableModule],
  templateUrl: './reportes-component.html',
  styleUrl: './reportes-component.css'
})
export class ReportesComponent implements OnInit {
  private reporteService = inject(ReporteService);
  resumen?: DashboardResumen;
  porEstado: ReporteItem[] = [];
  porCiudad: ReporteItem[] = [];
  porEscuela: ReporteEscuela[] = [];
  proximas: Reserva[] = [];
  displayedEscuela = ['escuelaNombre', 'ciudad', 'totalReservas', 'ingresosEstimados'];
  displayedProximas = ['usuarioNombre', 'escuelaNombre', 'fecha', 'estado'];

  ngOnInit(): void {
    this.reporteService.resumen().subscribe(data => this.resumen = data);
    this.reporteService.porEstado().subscribe(data => this.porEstado = data);
    this.reporteService.porCiudad().subscribe(data => this.porCiudad = data);
    this.reporteService.porEscuela().subscribe(data => this.porEscuela = data);
    this.reporteService.proximas().subscribe(data => this.proximas = data);
  }

  max(items: ReporteItem[]): number { return Math.max(1, ...items.map(i => i.cantidad)); }
}
