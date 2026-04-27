export interface Comentario {
  id?: number;
  contenido: string;
  usuarioId: number;
  postId: number;
  parentId?: number;
}
