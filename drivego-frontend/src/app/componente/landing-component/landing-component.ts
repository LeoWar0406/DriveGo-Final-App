import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';

@Component({
  selector: 'app-landing-component',
  imports: [CommonModule, RouterLink, MatButtonModule, MatIconModule],
  templateUrl: './landing-component.html',
  styleUrl: './landing-component.css'
})
export class LandingComponent {
  schools = [
    { name: 'Auto Escuela Peru', district: 'Santiago de Surco', price: 'S/ 450', score: '4.8', tag: 'A-I' },
    { name: 'Maneja Seguro', district: 'San Miguel', price: 'S/ 400', score: '4.9', tag: 'AI' },
    { name: 'Conduce Ya', district: 'La Molina', price: 'S/ 500', score: '4.6', tag: 'A-II' }
  ];

  benefits = [
    { icon: 'search', title: 'Busqueda y filtros', text: 'Encuentra escuelas por ciudad, nombre, distrito y precio desde un solo catalogo.' },
    { icon: 'event_available', title: 'Reserva online', text: 'El usuario inicia sesion, selecciona escuela y registra una clase con fecha y hora.' },
    { icon: 'map', title: 'APIs externas', text: 'Consulta ubicacion con OpenStreetMap y clima con Open-Meteo para planificar la clase.' },
    { icon: 'admin_panel_settings', title: 'Panel administrador', text: 'Gestiona escuelas, usuarios, reservas y reportes para tomar decisiones.' }
  ];

  flow = [
    { title: '1. Explora escuelas', text: 'Landing, catalogo responsive y filtros de busqueda.' },
    { title: '2. Revisa detalles', text: 'Precio, ciudad, descripcion, coordenadas y clima referencial.' },
    { title: '3. Reserva tu clase', text: 'Registro/login seguro con JWT y reserva protegida por rol.' },
    { title: '4. Administra', text: 'Mis reservas, cancelacion y dashboard administrativo.' }
  ];
}
