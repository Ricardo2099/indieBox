import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Post } from '../models/post.model';

@Injectable({
  providedIn: 'root',
})
export class PostService {
  private readonly postsUrl = `${environment.apiUrl}/posts`;

  constructor(private readonly http: HttpClient) {}

  getPosts(): Observable<Post[]> {
    return this.http.get<Post[]>(this.postsUrl);
  }

  crearPost(post: Post, usuarioId: number): Observable<Post> {
    return this.http.post<Post>(`${this.postsUrl}/${usuarioId}`, post);
  }

  actualizarPost(postId: number, post: Post): Observable<Post> {
    return this.http.put<Post>(`${this.postsUrl}/${postId}`, post);
  }

  eliminarPost(postId: number): Observable<void> {
    return this.http.delete<void>(`${this.postsUrl}/${postId}`);
  }
}
