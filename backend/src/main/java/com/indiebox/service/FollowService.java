package com.indiebox.service;

import com.indiebox.model.Follow;
import com.indiebox.model.Usuario;
import com.indiebox.repository.FollowRepository;
import com.indiebox.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FollowService {

    private final FollowRepository followRepository;
    private final UsuarioRepository usuarioRepository;

    public FollowService(FollowRepository followRepository, UsuarioRepository usuarioRepository) {
        this.followRepository = followRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public Follow seguirUsuario(Long followerId, Long followingId) {
        Usuario follower = usuarioRepository.findById(followerId)
                .orElseThrow(() -> new RuntimeException("Usuario follower no encontrado con id: " + followerId));

        Usuario following = usuarioRepository.findById(followingId)
                .orElseThrow(() -> new RuntimeException("Usuario following no encontrado con id: " + followingId));

        if (followerId.equals(followingId)) {
            throw new RuntimeException("Un usuario no puede seguirse a si mismo");
        }

        if (followRepository.existsByFollowerIdAndFollowingId(followerId, followingId)) {
            throw new RuntimeException("La relacion de seguimiento ya existe");
        }

        Follow follow = new Follow();
        follow.setFollower(follower);
        follow.setFollowing(following);

        return followRepository.save(follow);
    }

    public List<Usuario> obtenerSeguidos(Long followerId) {
        return followRepository.findByFollowerId(followerId)
                .stream()
                .map(Follow::getFollowing)
                .toList();
    }
}
