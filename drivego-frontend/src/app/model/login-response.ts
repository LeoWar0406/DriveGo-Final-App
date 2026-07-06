export interface LoginResponse {
  token: string;
  tipo: string;
  idUsuario: number;
  nombre: string;
  email: string;
  roles: string[];
}
