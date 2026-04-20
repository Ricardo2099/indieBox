package com.indiebox.controller;

import com.indiebox.model.Comentario;
import com.indiebox.service.ComentarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/comentarios")
public class ComentarioController {

    private final ComentarioService comentarioService;

    public ComentarioController(ComentarioService comentarioService) {
        this.comentarioService = comentarioService;
    }

    @PostMapping("/{usuarioId}/{postId}")
    public ResponseEntity<Comentario> crearComentario(@PathVariable Long usuarioId,
                                                      @PathVariable Long postId,
                                                      @RequestParam(required = false) Long parentId,
                                                      @RequestBody Comentario comentario) {
        try {
            Comentario comentarioCreado = comentarioService.crearComentario(usuarioId, postId, parentId, comentario);
            return ResponseEntity.status(HttpStatus.CREATED).body(comentarioCreado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/post/{postId}")
    public ResponseEntity<List<Comentario>> obtenerPorPost(@PathVariable Long postId) {
        return ResponseEntity.ok(comentarioService.obtenerPorPost(postId));
    }
}
