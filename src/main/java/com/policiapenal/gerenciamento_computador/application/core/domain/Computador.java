package com.policiapenal.gerenciamento_computador.application.core.domain;

import java.time.Instant;
import java.util.UUID;

public record Computador(
        UUID id,
        String nome,
        String ip,
        String macAddress,
        Integer idUnidade,
        Boolean ativo,
        Instant criadoEm,
        Instant atualizadoEm

) {}
