import { Component } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { AuthService } from '../../services/auth.service';
import { Usuario } from '../../models/usuario.model';

@Component({
  selector: 'app-register',
  templateUrl: './register.component.html',
  styleUrl: './register.component.scss',
})
export class RegisterComponent {
  usuario: Usuario = {
    nombre: '',
    email: '',
    password: '',
    bio: '',
    categoria: '',
    fotoPerfil: '',
  };

  errorMessage = '';

  constructor(private readonly authService: AuthService) {}

  onSubmit(): void {
    this.errorMessage = '';

    this.authService.register(this.usuario).subscribe({
      next: () => {
        console.log('Registro exitoso.');
        alert('Registro exitoso');
      },
      error: (error: unknown) => {
        this.errorMessage = this.getErrorMessage(error);
        console.error('Error en registro:', error);
      },
    });
  }

  private getErrorMessage(error: unknown): string {
    if (error instanceof HttpErrorResponse) {
      if (typeof error.error === 'string' && error.error.trim().length > 0) {
        return error.error;
      }

      return 'No se pudo registrar el usuario. Intenta nuevamente.';
    }

    if (error instanceof Error && error.message) {
      return error.message;
    }

    return 'Ocurrio un error inesperado.';
  }
}
