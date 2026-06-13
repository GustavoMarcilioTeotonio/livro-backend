package com.gustavo.CadastroLivro.dtos;

import com.gustavo.CadastroLivro.models.Livro;
import lombok.Data;

@Data
public class LivroDTO {

    private Long id;
    private String titulo;
    private String autor;
    private double preco;

    public LivroDTO(){

    }
    public LivroDTO(Livro livro){
        this.id = livro.getId();
        this.titulo = livro.getTitulo();
        this.autor = livro.getAutor();
        this.preco = livro.getPreco();




    }

}
