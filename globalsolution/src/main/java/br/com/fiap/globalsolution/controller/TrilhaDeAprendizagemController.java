package br.com.fiap.globalsolution.controller;

import br.com.fiap.globalsolution.model.TrilhaDeAprendizagem;
import br.com.fiap.globalsolution.service.TrilhaDeAprendizagemService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/trilhas") // Define a URL base
public class TrilhaDeAprendizagemController {

    @Autowired
    private TrilhaDeAprendizagemService trilhaService;

    // GET /trilhas - listar todas [cite: 41]
    @GetMapping
    public ResponseEntity<List<TrilhaDeAprendizagem>> listarTodas() {
        return ResponseEntity.ok(trilhaService.listarTodas());
    }

    // GET /trilhas/{id} - buscar por id [cite: 42]
    @GetMapping("/{id}")
    public ResponseEntity<TrilhaDeAprendizagem> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(trilhaService.buscarPorId(id));
    }

    // POST /trilhas - criar [cite: 43]
    @PostMapping
    public ResponseEntity<TrilhaDeAprendizagem> criar(@Valid @RequestBody TrilhaDeAprendizagem trilha) {
        TrilhaDeAprendizagem novaTrilha = trilhaService.criar(trilha);
        return new ResponseEntity<>(novaTrilha, HttpStatus.CREATED); // 201 Created
    }

    // PUT /trilhas/{id} - atualizar [cite: 44]
    @PutMapping("/{id}")
    public ResponseEntity<TrilhaDeAprendizagem> atualizar(@PathVariable Long id, @Valid @RequestBody TrilhaDeAprendizagem trilha) {
        TrilhaDeAprendizagem trilhaAtualizada = trilhaService.atualizar(id, trilha);
        return ResponseEntity.ok(trilhaAtualizada);
    }

    // DELETE /trilhas/{id} - remover [cite: 45]
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        trilhaService.remover(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }
}