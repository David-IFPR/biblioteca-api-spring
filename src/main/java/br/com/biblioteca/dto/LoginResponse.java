package br.com.biblioteca.dto;

import br.com.biblioteca.model.Perfil;

public record LoginResponse(
        String token,
        Perfil perfil
) {
}
