import { HttpInterceptorFn, HttpStatusCode } from '@angular/common/http';
import { catchError, throwError } from 'rxjs';

export const loginInterceptor: HttpInterceptorFn = (req, next) => {
  const token = localStorage.getItem('token');
  const authReq = token
    ? req.clone({ headers: req.headers.set('Authorization', `Bearer ${token}`) })
    : req;

  return next(authReq).pipe(
    catchError(error => {
      if (error.status === HttpStatusCode.Forbidden) {
        alert('No tienes permisos para realizar esta acción.');
      }
      if (error.status === HttpStatusCode.Unauthorized) {
        alert('Tu sesión no es válida o expiró. Vuelve a iniciar sesión.');
        localStorage.clear();
      }
      return throwError(() => error);
    })
  );
};
