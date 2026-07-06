export interface Reserva {
  idReserva?: number;
  usuarioId?: number;
  usuarioNombre?: string;
  usuarioEmail?: string;
  escuelaId: number;
  escuelaNombre?: string;
  ciudad?: string;
  distrito?: string;
  precio?: number;
  fecha: string;
  hora: string;
  estado?: string;
}
