package br.com.biblioteca.dto;

import br.com.biblioteca.model.Autor;

public record AutorResponse(
        Long id,
        String nome,
        String nacionalidade
) {

    public static AutorResponse from(Autor autor) {
        return new AutorResponse(autor.getId(), autor.getNome(), autor.getNacionalidade());
    }
}
