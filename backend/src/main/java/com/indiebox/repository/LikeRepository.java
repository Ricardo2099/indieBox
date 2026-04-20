package com.indiebox.repository;

import com.indiebox.model.Like;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LikeRepository extends JpaRepository<Like, Long> {

    boolean existsByUsuarioIdAndPostId(Long usuarioId, Long postId);

    long countByPostId(Long postId);

    List<Like> findByPostId(Long postId);
}
