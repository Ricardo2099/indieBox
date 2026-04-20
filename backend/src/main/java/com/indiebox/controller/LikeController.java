package com.indiebox.controller;

import com.indiebox.model.Like;
import com.indiebox.service.LikeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/likes")
public class LikeController {

    private final LikeService likeService;

    public LikeController(LikeService likeService) {
        this.likeService = likeService;
    }

    @PostMapping("/{usuarioId}/{postId}")
    public ResponseEntity<Like> darLike(@PathVariable Long usuarioId, @PathVariable Long postId) {
        try {
            Like like = likeService.darLike(usuarioId, postId);
            return ResponseEntity.status(HttpStatus.CREATED).body(like);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{usuarioId}/{postId}")
    public ResponseEntity<Void> quitarLike(@PathVariable Long usuarioId, @PathVariable Long postId) {
        try {
            likeService.quitarLike(usuarioId, postId);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/post/{postId}")
    public ResponseEntity<Long> contarLikes(@PathVariable Long postId) {
        return ResponseEntity.ok(likeService.contarLikes(postId));
    }
}
