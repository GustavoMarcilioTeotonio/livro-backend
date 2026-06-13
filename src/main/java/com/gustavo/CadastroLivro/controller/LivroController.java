package com.gustavo.CadastroLivro.controller;

import com.gustavo.CadastroLivro.dtos.LivroDTO;
import com.gustavo.CadastroLivro.models.Livro;
import com.gustavo.CadastroLivro.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/livros")
public class LivroController {

    @Autowired
    private LivroService livroService;

    @GetMapping("/{id}")
    public ResponseEntity<LivroDTO> buscarLivroPorId(@PathVariable Long id) {
        Livro livro = livroService.buscarLivroPorId(id);
        return ResponseEntity.ok(livroService.converterLivroParaLivroDTO(livro));
    }

    @GetMapping
    public ResponseEntity<List<LivroDTO>> listarLivros() {
        List<LivroDTO> livros = livroService.listarLivros();
        return ResponseEntity.ok(livros);
    }

    @PostMapping()
    public ResponseEntity<LivroDTO> salvarLivro(@RequestBody LivroDTO livroDTO) {
        livroDTO = livroService.salvarLivro(livroDTO);
        return ResponseEntity.ok(livroDTO);
    }

    @PutMapping()
    public ResponseEntity<LivroDTO> atualizarLivro(@RequestBody LivroDTO livroDTO) {
        livroDTO = livroService.atualizarLivro(livroDTO);
        return ResponseEntity.ok(livroDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarLivro(@PathVariable Long id) {
        livroService.deletarLivro(id);
        return ResponseEntity.noContent().build();
    }


}
