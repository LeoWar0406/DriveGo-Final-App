export interface ExternalLocation {
  displayName: string;
  latitud?: number;
  longitud?: number;
  fuente: string;
}

export interface Weather {
  temperatura?: number;
  viento?: number;
  descripcion: string;
  fuente: string;
}
