import { Component, OnInit } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { Post } from '../../models/post.model';
import { Comentario } from '../../models/comentario.model';
import { FeedService } from '../../services/feed.service';
import { InteractionService } from '../../services/interaction.service';

@Component({
  selector: 'app-feed',
  templateUrl: './feed.component.html',
  styleUrl: './feed.component.scss',
})
export class FeedComponent implements OnInit {
  private readonly usuarioIdFijo = 1;

  posts: Post[] = [];
  comentariosPorPost: Record<number, Comentario[]> = {};
  likesActivosPorPost: Record<number, boolean> = {};
  errorMessage = '';

  constructor(
    private readonly feedService: FeedService,
    private readonly interactionService: InteractionService
  ) {}

  ngOnInit(): void {
    this.cargarFeed();
  }

  cargarFeed(): void {
    this.errorMessage = '';

    this.feedService.getFeed(this.usuarioIdFijo).subscribe({
      next: (posts) => {
        this.posts = posts;
        this.cargarComentariosDeFeed();
      },
      error: (error: unknown) => {
        this.errorMessage = this.getErrorMessage(error);
      },
    });
  }

  cargarComentariosDeFeed(): void {
    this.posts.forEach((post) => {
      const postId = post.id;
      if (!postId) {
        return;
      }

      this.likesActivosPorPost[postId] = this.likesActivosPorPost[postId] ?? false;
      this.interactionService.getComentariosPorPost(postId).subscribe({
        next: (comentarios) => {
          this.comentariosPorPost[postId] = comentarios;
        },
        error: (error: unknown) => {
          this.errorMessage = this.getErrorMessage(error);
        },
      });
    });
  }

  darLike(postId?: number): void {
    if (!postId) {
      return;
    }

    this.errorMessage = '';
    this.likesActivosPorPost[postId] = true;
    this.interactionService.darLike(this.usuarioIdFijo, postId).subscribe({
      error: (error: unknown) => {
        this.likesActivosPorPost[postId] = false;
        this.errorMessage = this.getErrorMessage(error);
      },
    });
  }

  private getErrorMessage(error: unknown): string {
    if (error instanceof HttpErrorResponse) {
      if (typeof error.error === 'string' && error.error.trim().length > 0) {
        return error.error;
      }

      return 'No se pudo cargar el feed.';
    }

    if (error instanceof Error && error.message) {
      return error.message;
    }

    return 'Ocurrio un error inesperado.';
  }
}
