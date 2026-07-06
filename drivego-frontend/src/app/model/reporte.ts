export interface DashboardResumen {
  totalUsuarios: number;
  totalEscuelas: number;
  totalReservas: number;
  reservasPendientes: number;
  reservasCanceladas: number;
  reservasConfirmadas: number;
  ingresosEstimados: number;
  precioPromedioEscuela: number;
}

export interface ReporteItem {
  etiqueta: string;
  cantidad: number;
}

export interface ReporteEscuela {
  escuelaId: number;
  escuelaNombre: string;
  ciudad: string;
  totalReservas: number;
  ingresosEstimados: number;
}
