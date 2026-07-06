import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatIconModule } from '@angular/material/icon';
import { MatTabsModule } from '@angular/material/tabs';
import { AuthService } from '../../services/auth-service';

@Component({
  selector: 'app-login-component',
  imports: [CommonModule, ReactiveFormsModule, RouterLink, MatButtonModule, MatCardModule, MatFormFieldModule, MatInputModule, MatIconModule, MatTabsModule],
  templateUrl: './login-component.html',
  styleUrl: './login-component.css'
})
export class LoginComponent {
  private fb = inject(FormBuilder);
  private auth = inject(AuthService);
  private router = inject(Router);
  loading = false;
  error = '';

  loginForm = this.fb.group({
    email: ['admin@drivego.com', [Validators.required, Validators.email]],
    password: ['123456', [Validators.required, Validators.minLength(6)]]
  });

  registerForm = this.fb.group({
    nombre: ['', [Validators.required, Validators.minLength(3)]],
    email: ['', [Validators.required, Validators.email]],
    password: ['', [Validators.required, Validators.minLength(6)]]
  });

  login(): void {
    if (this.loginForm.invalid) return;
    this.loading = true;
    this.error = '';
    this.auth.login(this.loginForm.getRawValue() as any).subscribe({
      next: () => this.router.navigate(['/escuelas']),
      error: err => { this.error = err?.error?.mensaje || 'No se pudo iniciar sesión'; this.loading = false; },
      complete: () => this.loading = false
    });
  }

  register(): void {
    if (this.registerForm.invalid) return;
    this.loading = true;
    this.error = '';
    this.auth.register(this.registerForm.getRawValue() as any).subscribe({
      next: () => this.router.navigate(['/escuelas']),
      error: err => { this.error = err?.error?.mensaje || 'No se pudo registrar la cuenta'; this.loading = false; },
      complete: () => this.loading = false
    });
  }
}
