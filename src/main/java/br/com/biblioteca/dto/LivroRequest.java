package br.com.biblioteca.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record LivroRequest(
        @NotBlank(message = "Título é obrigatório")
        String titulo,

        @NotBlank(message = "ISBN é obrigatório")
        String isbn,

        @NotNull(message = "Ano de publicação é obrigatório")
        @Positive(message = "Ano de publicação deve ser positivo")
        Integer anoPublicacao,

        @NotBlank(message = "Gênero é obrigatório")
        String genero,

        @NotNull(message = "Quantidade disponível é obrigatória")
        @PositiveOrZero(message = "Quantidade disponível não pode ser negativa")
        Integer quantidadeDisponivel,

        @NotNull(message = "Autor é obrigatório")
        Long autorId
) {
}
