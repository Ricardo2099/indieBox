import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, map, tap } from 'rxjs';
import { environment } from '../../environments/environment';
import { LoginRequest } from '../models/login-request.model';

type LoginResponse = { token?: string } | string;

@Injectable({
  providedIn: 'root',
})
export class AuthService {
  private readonly loginUrl = `${environment.apiUrl}/usuarios/login`;
  private readonly tokenKey = 'token';

  constructor(private readonly http: HttpClient) {}

  login(loginRequest: LoginRequest): Observable<string> {
    return this.http.post<LoginResponse>(this.loginUrl, loginRequest).pipe(
      map((response) => {
        if (typeof response === 'string') {
          return response;
        }

        return response.token ?? '';
      }),
      tap((token) => {
        if (!token) {
          throw new Error('Respuesta de login invalida: token vacio.');
        }

        localStorage.setItem(this.tokenKey, token);
      })
    );
  }
}
