import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Post } from '../models/post.model';

@Injectable({
  providedIn: 'root',
})
export class FeedService {
  private readonly feedUrl = `${environment.apiUrl}/feed`;

  constructor(private readonly http: HttpClient) {}

  getFeed(usuarioId: number): Observable<Post[]> {
    return this.http.get<Post[]>(`${this.feedUrl}/${usuarioId}`);
  }
}
