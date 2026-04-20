package com.indiebox.service;

import com.indiebox.model.Like;
import com.indiebox.model.Post;
import com.indiebox.model.Usuario;
import com.indiebox.repository.LikeRepository;
import com.indiebox.repository.PostRepository;
import com.indiebox.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class LikeService {

    private final LikeRepository likeRepository;
    private final UsuarioRepository usuarioRepository;
    private final PostRepository postRepository;

    public LikeService(LikeRepository likeRepository,
                       UsuarioRepository usuarioRepository,
                       PostRepository postRepository) {
        this.likeRepository = likeRepository;
        this.usuarioRepository = usuarioRepository;
        this.postRepository = postRepository;
    }

    public Like darLike(Long usuarioId, Long postId) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + usuarioId));

        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post no encontrado con id: " + postId));

        if (likeRepository.existsByUsuarioIdAndPostId(usuarioId, postId)) {
            throw new RuntimeException("El usuario ya dio like a este post");
        }

        Like like = new Like();
        like.setUsuario(usuario);
        like.setPost(post);

        return likeRepository.save(like);
    }

    public void quitarLike(Long usuarioId, Long postId) {
        Like like = likeRepository.findByPostId(postId)
                .stream()
                .filter(item -> item.getUsuario().getId().equals(usuarioId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Like no encontrado para usuario y post"));

        likeRepository.delete(like);
    }

    public long contarLikes(Long postId) {
        return likeRepository.countByPostId(postId);
    }
}
