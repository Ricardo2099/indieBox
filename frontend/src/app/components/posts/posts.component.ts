import { Component, OnInit } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { Post } from '../../models/post.model';
import { PostService } from '../../services/post.service';
import { Comentario } from '../../models/comentario.model';
import { InteractionService } from '../../services/interaction.service';

@Component({
  selector: 'app-posts',
  templateUrl: './posts.component.html',
  styleUrl: './posts.component.scss',
})
export class PostsComponent implements OnInit {
  private readonly usuarioIdFijo = 1;

  posts: Post[] = [];
  errorMessage = '';

  nuevoPost: Post = {
    contenido: '',
    imagenUrl: '',
    categoria: '',
    usuarioId: this.usuarioIdFijo,
  };

  editingPostId: number | null = null;
  editContenido = '';
  editCategoria = '';

  comentariosPorPost: Record<number, Comentario[]> = {};
  nuevoComentarioPorPost: Record<number, string> = {};
  respuestaActivaPorComentario: Record<number, boolean> = {};
  nuevaRespuestaPorComentario: Record<number, string> = {};
  likesActivosPorPost: Record<number, boolean> = {};

  constructor(
    private readonly postService: PostService,
    private readonly interactionService: InteractionService
  ) {}

  ngOnInit(): void {
    this.cargarPosts();
  }

  cargarPosts(): void {
    this.errorMessage = '';

    this.postService.getPosts().subscribe({
      next: (posts) => {
        this.posts = posts;
        this.cargarComentariosDePosts();
      },
      error: (error: unknown) => {
        this.errorMessage = this.getErrorMessage(error);
      },
    });
  }

  cargarComentariosDePosts(): void {
    this.posts.forEach((post) => {
      if (!post.id) {
        return;
      }

      this.nuevoComentarioPorPost[post.id] = this.nuevoComentarioPorPost[post.id] ?? '';
      this.likesActivosPorPost[post.id] = this.likesActivosPorPost[post.id] ?? false;
      this.cargarComentariosPorPost(post.id);
    });
  }

  cargarComentariosPorPost(postId: number): void {
    this.interactionService.getComentariosPorPost(postId).subscribe({
      next: (comentarios) => {
        this.comentariosPorPost[postId] = comentarios;
      },
      error: (error: unknown) => {
        this.errorMessage = this.getErrorMessage(error);
      },
    });
  }

  onSubmit(): void {
    this.errorMessage = '';

    this.postService.crearPost(this.nuevoPost, this.usuarioIdFijo).subscribe({
      next: () => {
        this.nuevoPost = {
          contenido: '',
          imagenUrl: '',
          categoria: '',
          usuarioId: this.usuarioIdFijo,
        };
        this.cargarPosts();
      },
      error: (error: unknown) => {
        this.errorMessage = this.getErrorMessage(error);
      },
    });
  }

  iniciarEdicion(post: Post): void {
    this.editingPostId = post.id ?? null;
    this.editContenido = post.contenido;
    this.editCategoria = post.categoria;
  }

  guardarEdicion(post: Post): void {
    if (!post.id) {
      return;
    }

    const postActualizado: Post = {
      ...post,
      contenido: this.editContenido,
      categoria: this.editCategoria,
    };

    this.postService.actualizarPost(post.id, postActualizado).subscribe({
      next: () => {
        this.editingPostId = null;
        this.editContenido = '';
        this.editCategoria = '';
        this.cargarPosts();
      },
      error: (error: unknown) => {
        this.errorMessage = this.getErrorMessage(error);
      },
    });
  }

  cancelarEdicion(): void {
    this.editingPostId = null;
    this.editContenido = '';
    this.editCategoria = '';
  }

  eliminar(postId?: number): void {
    if (!postId) {
      return;
    }

    this.errorMessage = '';
    this.postService.eliminarPost(postId).subscribe({
      next: () => {
        this.cargarPosts();
      },
      error: (error: unknown) => {
        this.errorMessage = this.getErrorMessage(error);
      },
    });
  }

  comentar(postId?: number): void {
    if (!postId) {
      return;
    }

    const comentario = (this.nuevoComentarioPorPost[postId] ?? '').trim();
    if (!comentario) {
      return;
    }

    this.errorMessage = '';
    this.interactionService
      .crearComentario(this.usuarioIdFijo, postId, comentario)
      .subscribe({
        next: () => {
          this.nuevoComentarioPorPost[postId] = '';
          this.cargarComentariosPorPost(postId);
        },
        error: (error: unknown) => {
          this.errorMessage = this.getErrorMessage(error);
        },
      });
  }

  mostrarRespuesta(comentarioId?: number): void {
    if (!comentarioId) {
      return;
    }

    this.respuestaActivaPorComentario[comentarioId] =
      !this.respuestaActivaPorComentario[comentarioId];
  }

  responder(postId?: number, parentId?: number): void {
    if (!postId || !parentId) {
      return;
    }

    const respuesta = (this.nuevaRespuestaPorComentario[parentId] ?? '').trim();
    if (!respuesta) {
      return;
    }

    this.errorMessage = '';
    this.interactionService
      .crearComentario(this.usuarioIdFijo, postId, respuesta, parentId)
      .subscribe({
        next: () => {
          this.nuevaRespuestaPorComentario[parentId] = '';
          this.respuestaActivaPorComentario[parentId] = false;
          this.cargarComentariosPorPost(postId);
        },
        error: (error: unknown) => {
          this.errorMessage = this.getErrorMessage(error);
        },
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

  quitarLike(postId?: number): void {
    if (!postId) {
      return;
    }

    this.errorMessage = '';
    this.likesActivosPorPost[postId] = false;
    this.interactionService.quitarLike(this.usuarioIdFijo, postId).subscribe({
      error: (error: unknown) => {
        this.likesActivosPorPost[postId] = true;
        this.errorMessage = this.getErrorMessage(error);
      },
    });
  }

  private getErrorMessage(error: unknown): string {
    if (error instanceof HttpErrorResponse) {
      if (typeof error.error === 'string' && error.error.trim().length > 0) {
        return error.error;
      }

      return 'No se pudo procesar la operacion de posts.';
    }

    if (error instanceof Error && error.message) {
      return error.message;
    }

    return 'Ocurrio un error inesperado.';
  }
}
