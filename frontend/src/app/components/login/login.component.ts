import { Component } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { AuthService } from '../../services/auth.service';
import { LoginRequest } from '../../models/login-request.model';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrl: './login.component.scss',
})
export class LoginComponent {
  loginRequest: LoginRequest = {
    email: '',
    password: '',
  };

  errorMessage = '';

  constructor(private readonly authService: AuthService) {}

  onSubmit(): void {
    this.errorMessage = '';

    this.authService.login(this.loginRequest).subscribe({
      next: () => {
        console.log('Login exitoso. Token guardado en localStorage.');
        alert('Login exitoso');
      },
      error: (error: unknown) => {
        this.errorMessage = this.getErrorMessage(error);
        console.error('Error en login:', error);
      },
    });
  }

  private getErrorMessage(error: unknown): string {
    if (error instanceof HttpErrorResponse) {
      if (typeof error.error === 'string' && error.error.trim().length > 0) {
        return error.error;
      }

      if (error.status === 401) {
        return 'Credenciales invalidas.';
      }

      return 'No se pudo iniciar sesion. Intenta nuevamente.';
    }

    if (error instanceof Error && error.message) {
      return error.message;
    }

    return 'Ocurrio un error inesperado.';
  }
}
