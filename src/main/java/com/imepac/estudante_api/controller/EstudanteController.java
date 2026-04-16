package com.imepac.estudante_api.controller;

import com.imepac.estudante_api.model.Estudante;
import com.imepac.estudante_api.repository.EstudanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/estudantes")
public class EstudanteController {

    @Autowired
    private EstudanteRepository repository;

    @GetMapping
    public List<Estudante> listarTodos() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estudante> buscarPorId(@PathVariable Long id) {
        Optional<Estudante> estudante = repository.findById(id);
        if (estudante.isPresent()) {
            return ResponseEntity.ok(estudante.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public Estudante cadastrar(@RequestBody Estudante estudante) {
        return repository.save(estudante);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudante> atualizar(@PathVariable Long id, @RequestBody Estudante dadosNovos) {
        Optional<Estudante> optional = repository.findById(id);
        if (optional.isPresent()) {
            Estudante estudante = optional.get();
            estudante.setNome(dadosNovos.getNome());
            estudante.setEmail(dadosNovos.getEmail());
            estudante.setCurso(dadosNovos.getCurso());
            estudante.setMedia(dadosNovos.getMedia());
            return ResponseEntity.ok(repository.save(estudante));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}