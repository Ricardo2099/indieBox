import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Comentario } from '../models/comentario.model';

@Injectable({
  providedIn: 'root',
})
export class InteractionService {
  private readonly comentariosUrl = `${environment.apiUrl}/comentarios`;
  private readonly likesUrl = `${environment.apiUrl}/likes`;

  constructor(private readonly http: HttpClient) {}

  getComentariosPorPost(postId: number): Observable<Comentario[]> {
    return this.http.get<Comentario[]>(`${this.comentariosUrl}/post/${postId}`);
  }

  crearComentario(
    usuarioId: number,
    postId: number,
    comentario: string,
    parentId?: number
  ): Observable<Comentario> {
    const payload: { contenido: string; parentId?: number } = {
      contenido: comentario,
    };

    if (parentId !== undefined) {
      payload.parentId = parentId;
    }

    return this.http.post<Comentario>(
      `${this.comentariosUrl}/${usuarioId}/${postId}`,
      payload
    );
  }

  darLike(usuarioId: number, postId: number): Observable<unknown> {
    return this.http.post(`${this.likesUrl}/${usuarioId}/${postId}`, {});
  }

  quitarLike(usuarioId: number, postId: number): Observable<unknown> {
    return this.http.delete(`${this.likesUrl}/${usuarioId}/${postId}`);
  }
}
