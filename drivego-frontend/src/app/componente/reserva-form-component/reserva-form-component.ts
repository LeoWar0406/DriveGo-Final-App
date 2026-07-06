import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { Escuela } from '../../model/escuela';
import { EscuelaService } from '../../services/escuela-service';
import { ReservaService } from '../../services/reserva-service';
import { ExternalService } from '../../services/external-service';
import { Weather } from '../../model/external';

@Component({
  selector: 'app-reserva-form-component',
  imports: [CommonModule, ReactiveFormsModule, MatButtonModule, MatCardModule, MatFormFieldModule, MatInputModule],
  templateUrl: './reserva-form-component.html',
  styleUrl: './reserva-form-component.css'
})
export class ReservaFormComponent implements OnInit {
  private fb = inject(FormBuilder);
  private route = inject(ActivatedRoute);
  private router = inject(Router);
  private escuelaService = inject(EscuelaService);
  private reservaService = inject(ReservaService);
  private externalService = inject(ExternalService);
  escuela?: Escuela;
  weather?: Weather;
  loading = false;

  form = this.fb.group({
    fecha: [new Date().toISOString().slice(0, 10), [Validators.required]],
    hora: ['09:00', [Validators.required]]
  });

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.escuelaService.obtener(id).subscribe(e => {
      this.escuela = e;
      if (e.latitud != null && e.longitud != null) {
        this.externalService.weather(e.latitud, e.longitud).subscribe(w => this.weather = w);
      }
    });
  }

  reservar(): void {
    if (!this.escuela?.idEscuela || this.form.invalid) return;
    this.loading = true;
    this.reservaService.crear({ escuelaId: this.escuela.idEscuela, fecha: this.form.value.fecha!, hora: this.form.value.hora! }).subscribe({
      next: () => this.router.navigate(['/mis-reservas']),
      error: err => { alert(err?.error?.mensaje || 'No se pudo crear la reserva'); this.loading = false; },
      complete: () => this.loading = false
    });
  }
}
