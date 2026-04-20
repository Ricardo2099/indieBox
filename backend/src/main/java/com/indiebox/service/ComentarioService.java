package com.indiebox.service;

import com.indiebox.model.Comentario;
import com.indiebox.model.Post;
import com.indiebox.model.Usuario;
import com.indiebox.repository.ComentarioRepository;
import com.indiebox.repository.PostRepository;
import com.indiebox.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComentarioService {

    private final ComentarioRepository comentarioRepository;
    private final UsuarioRepository usuarioRepository;
    private final PostRepository postRepository;

    public ComentarioService(ComentarioRepository comentarioRepository,
                             UsuarioRepository usuarioRepository,
                             PostRepository postRepository) {
        this.comentarioRepository = comentarioRepository;
        this.usuarioRepository = usuarioRepository;
        this.postRepository = postRepository;
    }

    public Comentario crearComentario(Long usuarioId, Long postId, Long parentId, Comentario comentario) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + usuarioId));

        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post no encontrado con id: " + postId));

        if (parentId != null) {
            Comentario parentComentario = comentarioRepository.findById(parentId)
                .orElseThrow(() -> new RuntimeException("Comentario padre no encontrado con id: " + parentId));
            comentario.setParentComentario(parentComentario);
        }

        comentario.setUsuario(usuario);
        comentario.setPost(post);

        return comentarioRepository.save(comentario);
    }

    public List<Comentario> obtenerPorPost(Long postId) {
        return comentarioRepository.findByPostId(postId);
    }
}
