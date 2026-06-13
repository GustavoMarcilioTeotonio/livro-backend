package com.gustavo.CadastroLivro.models;

import com.gustavo.CadastroLivro.dtos.LivroDTO;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data                                         //o que o @Data faz??//
@Table(name = "livros") //o que é isso??
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String autor;
    private double preco;

    public Livro (){ //porque um construtor vazio??"

    }

    public Livro(Long id, String titulo, String autor, double preco){  //parametros
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.preco = preco;

    }

    public Livro(LivroDTO livroDTO){
        this.id = livroDTO.getId();
        this.titulo = livroDTO.getTitulo();
        this.autor = livroDTO.getAutor();
        this.preco = livroDTO.getPreco();
    }



}
