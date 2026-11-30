package br.com.biblioteca.exception;

import java.time.LocalDateTime;
import java.util.List;

public record ErroResponse(
        int status,
        String mensagem,
        LocalDateTime dataHora,
        List<String> erros
) {

    public ErroResponse(int status, String mensagem, LocalDateTime dataHora) {
        this(status, mensagem, dataHora, null);
    }
}
