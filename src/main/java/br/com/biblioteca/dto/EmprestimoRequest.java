package br.com.biblioteca.dto;

import jakarta.validation.constraints.NotNull;

public record EmprestimoRequest(
        @NotNull(message = "Usuário é obrigatório")
        Long usuarioId,

        @NotNull(message = "Livro é obrigatório")
        Long livroId
) {
}
