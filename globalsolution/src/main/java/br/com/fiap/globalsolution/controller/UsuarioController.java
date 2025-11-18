package br.com.fiap.globalsolution.controller;

import br.com.fiap.globalsolution.model.Usuario;
import br.com.fiap.globalsolution.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/usuarios") // Define a URL base para este controller
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // GET /usuarios - listar todos [cite: 41]
    @GetMapping
    public ResponseEntity<List<Usuario>> listarTodos() {
        return ResponseEntity.ok(usuarioService.listarTodos()); // Status 200 OK
    }

    // GET /usuarios/{id} - buscar por id [cite: 42]
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.buscarPorId(id)); // 200 OK (ou 404 se não achar)
    }

    // POST /usuarios - criar [cite: 43]
    @PostMapping
    public ResponseEntity<Usuario> criar(@Valid @RequestBody Usuario usuario) {
        Usuario novoUsuario = usuarioService.criar(usuario);
        // Retorna Status 201 Created [cite: 48]
        return new ResponseEntity<>(novoUsuario, HttpStatus.CREATED);
    }

    // PUT /usuarios/{id} - atualizar [cite: 44]
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> atualizar(@PathVariable Long id, @Valid @RequestBody Usuario usuario) {
        Usuario usuarioAtualizado = usuarioService.atualizar(id, usuario);
        return ResponseEntity.ok(usuarioAtualizado); // 200 OK
    }

    // DELETE /usuarios/{id} - remover [cite: 45]
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        usuarioService.remover(id);
        return ResponseEntity.noContent().build(); // Status 204 No Content [cite: 48]
    }
}