package com.indiebox.repository;

import com.indiebox.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    List<Post> findByUsuarioId(Long usuarioId);

    List<Post> findByUsuarioIdIn(List<Long> usuarioIds);

    List<Post> findByCategoria(String categoria);

    List<Post> findByContenidoContaining(String contenido);
}
