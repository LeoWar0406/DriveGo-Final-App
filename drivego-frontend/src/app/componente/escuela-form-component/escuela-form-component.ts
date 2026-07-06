import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatCheckboxModule } from '@angular/material/checkbox';
import { EscuelaService } from '../../services/escuela-service';
import { ExternalService } from '../../services/external-service';

@Component({
  selector: 'app-escuela-form-component',
  imports: [CommonModule, ReactiveFormsModule, MatButtonModule, MatCardModule, MatFormFieldModule, MatInputModule, MatCheckboxModule],
  templateUrl: './escuela-form-component.html',
  styleUrl: './escuela-form-component.css'
})
export class EscuelaFormComponent implements OnInit {
  private fb = inject(FormBuilder);
  private route = inject(ActivatedRoute);
  private router = inject(Router);
  private escuelaService = inject(EscuelaService);
  private externalService = inject(ExternalService);
  id?: number;
  loading = false;

  form = this.fb.group({
    nombre: ['', [Validators.required, Validators.minLength(3)]],
    ciudad: ['', [Validators.required]],
    distrito: [''],
    direccion: [''],
    telefono: [''],
    precio: [250, [Validators.required, Validators.min(1)]],
    descripcion: ['', [Validators.maxLength(500)]],
    latitud: [null as number | null],
    longitud: [null as number | null],
    calificacionPromedio: [4.5, [Validators.min(0), Validators.max(5)]],
    activa: [true]
  });

  ngOnInit(): void {
    const idParam = this.route.snapshot.paramMap.get('id');
    if (idParam) {
      this.id = Number(idParam);
      this.escuelaService.obtener(this.id).subscribe(e => this.form.patchValue(e as any));
    }
  }

  geocodificar(): void {
    const direccion = this.form.value.direccion || this.form.value.nombre || 'Lima';
    const ciudad = this.form.value.ciudad || 'Lima';
    this.externalService.geocode(direccion, ciudad).subscribe(location => {
      this.form.patchValue({ latitud: location.latitud || null, longitud: location.longitud || null });
      alert(`Ubicación consultada desde ${location.fuente}: ${location.displayName}`);
    });
  }

  guardar(): void {
    if (this.form.invalid) return;
    this.loading = true;
    const payload = this.form.getRawValue() as any;
    const request = this.id ? this.escuelaService.actualizar(this.id, payload) : this.escuelaService.registrar(payload);
    request.subscribe({
      next: () => this.router.navigate(['/escuelas']),
      error: err => { alert(err?.error?.mensaje || 'No se pudo guardar'); this.loading = false; },
      complete: () => this.loading = false
    });
  }
}
