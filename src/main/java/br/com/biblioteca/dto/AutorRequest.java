package br.com.biblioteca.dto;

import jakarta.validation.constraints.NotBlank;

public record AutorRequest(
        @NotBlank(message = "Nome é obrigatório")
        String nome,

        @NotBlank(message = "Nacionalidade é obrigatória")
        String nacionalidade
) {
}
