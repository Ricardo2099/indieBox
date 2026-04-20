package com.indiebox.controller;

import com.indiebox.model.Follow;
import com.indiebox.model.Usuario;
import com.indiebox.service.FollowService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/follow")
public class FollowController {

    private final FollowService followService;

    public FollowController(FollowService followService) {
        this.followService = followService;
    }

    @PostMapping("/{followerId}/{followingId}")
    public ResponseEntity<Follow> seguirUsuario(@PathVariable Long followerId, @PathVariable Long followingId) {
        try {
            Follow follow = followService.seguirUsuario(followerId, followingId);
            return ResponseEntity.status(HttpStatus.CREATED).body(follow);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{followerId}")
    public ResponseEntity<List<Usuario>> obtenerSeguidos(@PathVariable Long followerId) {
        return ResponseEntity.ok(followService.obtenerSeguidos(followerId));
    }
}
