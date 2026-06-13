package com.gustavo.CadastroLivro.service;

import com.gustavo.CadastroLivro.dtos.LivroDTO;
import com.gustavo.CadastroLivro.models.Livro;
import com.gustavo.CadastroLivro.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.Objects.isNull;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    public LivroDTO salvarLivro(LivroDTO livroDTO) {
        Livro livro = converterLivroDTOParaLivro(livroDTO);
        livro = livroRepository.save(livro);
        return converterLivroParaLivroDTO(livro);
    }

    public Livro converterLivroDTOParaLivro (LivroDTO livroDTO){
        Livro livro = new Livro(livroDTO);
        livro.setTitulo(livroDTO.getTitulo());
        livro.setAutor(livroDTO.getAutor());
        livro.setPreco(livroDTO.getPreco());
        return livro;
    }

    public LivroDTO converterLivroParaLivroDTO (Livro livro){
        LivroDTO livroDTO = new LivroDTO(livro);
        livroDTO.setTitulo(livro.getTitulo());
        livroDTO.setAutor(livro.getAutor());
        livroDTO.setPreco(livro.getPreco());
        return livroDTO;
    }

    public Livro buscarLivroPorId(Long id) {
        return livroRepository.findById(id).orElseThrow(() ->new IllegalArgumentException("Livro não encontrado!"));
    }

    public List<LivroDTO> listarLivros() {
        return livroRepository.findAll()
                .stream()
                .map(this::converterLivroParaLivroDTO)
                .toList();
    }

    public LivroDTO atualizarLivro(LivroDTO livroDTO) {
        if (isNull(livroDTO.getId())) {
            throw new IllegalArgumentException("ID do livro é obrigatório para atualizar");
        }

        Livro livro = livroRepository.findById(livroDTO.getId())
                .orElseThrow(() -> new IllegalArgumentException("Livro não encontrado!"));

        livro.setTitulo(livroDTO.getTitulo());
        livro.setAutor(livroDTO.getAutor());
        livro.setPreco(livroDTO.getPreco());

        livro = livroRepository.save(livro);

        return converterLivroParaLivroDTO(livro);
    }

    public void deletarLivro(Long id) {
        livroRepository.deleteById(id);
    }
}
