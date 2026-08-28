package com.policiapenal.gerenciamento_computador.adapter.in.handler;

import java.time.LocalDateTime;

public record ErroResponse(
        int status,
        String mensagem,
        LocalDateTime timestamp
) {
}
