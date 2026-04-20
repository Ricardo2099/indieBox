package com.indiebox.controller;

import com.indiebox.model.Post;
import com.indiebox.service.PostService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping("/{usuarioId}")
    public ResponseEntity<Post> crearPost(@RequestBody Post post, @PathVariable Long usuarioId) {
        try {
            Post postCreado = postService.crearPost(post, usuarioId);
            return ResponseEntity.status(HttpStatus.CREATED).body(postCreado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<Post>> obtenerTodos() {
        return ResponseEntity.ok(postService.obtenerTodos());
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<Post>> obtenerPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(postService.obtenerPorUsuario(usuarioId));
    }

    @GetMapping("/feed/{usuarioId}")
    public ResponseEntity<List<Post>> obtenerFeed(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(postService.obtenerFeed(usuarioId));
    }

    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<Post>> buscarPorCategoria(@PathVariable String categoria) {
        return ResponseEntity.ok(postService.buscarPorCategoria(categoria));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Post>> buscarPorTexto(@RequestParam String texto) {
        return ResponseEntity.ok(postService.buscarPorTexto(texto));
    }

    @PutMapping("/{postId}")
    public ResponseEntity<Post> actualizarPost(@PathVariable Long postId, @RequestBody Post datosActualizados) {
        try {
            Post postActualizado = postService.actualizarPost(postId, datosActualizados);
            return ResponseEntity.ok(postActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{postId}")
    public ResponseEntity<Void> eliminarPost(@PathVariable Long postId) {
        try {
            postService.eliminarPost(postId);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
