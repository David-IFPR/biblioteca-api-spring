package br.com.biblioteca.dto;

import br.com.biblioteca.model.Livro;

public record LivroResponse(
        Long id,
        String titulo,
        String isbn,
        Integer anoPublicacao,
        String genero,
        Integer quantidadeDisponivel,
        Long autorId,
        String autorNome
) {

    public static LivroResponse from(Livro livro) {
        return new LivroResponse(
                livro.getId(),
                livro.getTitulo(),
                livro.getIsbn(),
                livro.getAnoPublicacao(),
                livro.getGenero(),
                livro.getQuantidadeDisponivel(),
                livro.getAutor().getId(),
                livro.getAutor().getNome()
        );
    }
}
