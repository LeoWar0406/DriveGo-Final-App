export interface Escuela {
  idEscuela?: number;
  nombre: string;
  ciudad: string;
  distrito?: string;
  direccion?: string;
  telefono?: string;
  precio: number;
  descripcion?: string;
  latitud?: number;
  longitud?: number;
  calificacionPromedio?: number;
  activa?: boolean;
}
