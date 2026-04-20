package com.indiebox.service;

import com.indiebox.model.Post;
import com.indiebox.model.Usuario;
import com.indiebox.repository.FollowRepository;
import com.indiebox.repository.PostRepository;
import com.indiebox.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final UsuarioRepository usuarioRepository;
    private final FollowRepository followRepository;

    public PostService(PostRepository postRepository,
                       UsuarioRepository usuarioRepository,
                       FollowRepository followRepository) {
        this.postRepository = postRepository;
        this.usuarioRepository = usuarioRepository;
        this.followRepository = followRepository;
    }

    public Post crearPost(Post post, Long usuarioId) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + usuarioId));

        post.setUsuario(usuario);
        return postRepository.save(post);
    }

    public List<Post> obtenerTodos() {
        return postRepository.findAll();
    }

    public List<Post> obtenerPorUsuario(Long usuarioId) {
        return postRepository.findByUsuarioId(usuarioId);
    }

    public List<Post> obtenerFeed(Long usuarioId) {
        List<Long> seguidosIds = followRepository.findByFollowerId(usuarioId)
                .stream()
                .map(follow -> follow.getFollowing().getId())
                .toList();

        if (seguidosIds.isEmpty()) {
            return Collections.emptyList();
        }

        return postRepository.findByUsuarioIdIn(seguidosIds);
    }

    public Post actualizarPost(Long postId, Post datosActualizados) {
        Post postExistente = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post no encontrado con id: " + postId));

        postExistente.setContenido(datosActualizados.getContenido());
        postExistente.setImagenUrl(datosActualizados.getImagenUrl());
        postExistente.setCategoria(datosActualizados.getCategoria());

        return postRepository.save(postExistente);
    }

    public void eliminarPost(Long postId) {
        if (!postRepository.existsById(postId)) {
            throw new RuntimeException("Post no encontrado con id: " + postId);
        }
        postRepository.deleteById(postId);
    }

    public List<Post> buscarPorCategoria(String categoria) {
        return postRepository.findByCategoria(categoria);
    }

    public List<Post> buscarPorTexto(String texto) {
        return postRepository.findByContenidoContaining(texto);
    }
}
