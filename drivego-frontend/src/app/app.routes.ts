import { Routes } from '@angular/router';
import { LandingComponent } from './componente/landing-component/landing-component';
import { LoginComponent } from './componente/login-component/login-component';
import { EscuelaListarComponent } from './componente/escuela-listar-component/escuela-listar-component';
import { EscuelaFormComponent } from './componente/escuela-form-component/escuela-form-component';
import { ReservaFormComponent } from './componente/reserva-form-component/reserva-form-component';
import { MisReservasComponent } from './componente/mis-reservas-component/mis-reservas-component';
import { AdminReservasComponent } from './componente/admin-reservas-component/admin-reservas-component';
import { ReportesComponent } from './componente/reportes-component/reportes-component';
import { UsuariosComponent } from './componente/usuarios-component/usuarios-component';
import { TermsComponent } from './componente/terms-component/terms-component';
import { AuthGuard } from './guards/auth-guard';

export const routes: Routes = [
  { path: '', component: LandingComponent },
  { path: 'login', component: LoginComponent },
  { path: 'terminos', component: TermsComponent },
  { path: 'escuelas', component: EscuelaListarComponent },
  { path: 'reservar/:id', component: ReservaFormComponent, canActivate: [AuthGuard], data: { roles: ['ROLE_USER', 'ROLE_ADMIN'] } },
  { path: 'mis-reservas', component: MisReservasComponent, canActivate: [AuthGuard], data: { roles: ['ROLE_USER', 'ROLE_ADMIN'] } },
  { path: 'admin/escuelas/nuevo', component: EscuelaFormComponent, canActivate: [AuthGuard], data: { roles: ['ROLE_ADMIN'] } },
  { path: 'admin/escuelas/:id', component: EscuelaFormComponent, canActivate: [AuthGuard], data: { roles: ['ROLE_ADMIN'] } },
  { path: 'admin/reservas', component: AdminReservasComponent, canActivate: [AuthGuard], data: { roles: ['ROLE_ADMIN'] } },
  { path: 'admin/reportes', component: ReportesComponent, canActivate: [AuthGuard], data: { roles: ['ROLE_ADMIN'] } },
  { path: 'admin/usuarios', component: UsuariosComponent, canActivate: [AuthGuard], data: { roles: ['ROLE_ADMIN'] } },
  { path: '**', redirectTo: '' }
];
