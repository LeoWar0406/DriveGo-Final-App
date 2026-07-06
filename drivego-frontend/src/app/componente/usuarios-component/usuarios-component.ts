import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatCardModule } from '@angular/material/card';
import { MatTableModule } from '@angular/material/table';
import { Usuario } from '../../model/usuario';
import { UsuarioService } from '../../services/usuario-service';

@Component({
  selector: 'app-usuarios-component',
  imports: [CommonModule, MatCardModule, MatTableModule],
  templateUrl: './usuarios-component.html',
  styleUrl: './usuarios-component.css'
})
export class UsuariosComponent implements OnInit {
  private usuarioService = inject(UsuarioService);
  usuarios: Usuario[] = [];
  displayedColumns = ['id', 'nombre', 'email', 'roles'];
  ngOnInit(): void { this.usuarioService.listar().subscribe(data => this.usuarios = data); }
}
