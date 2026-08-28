package com.policiapenal.gerenciamento_computador.adapter.out.request;

import lombok.Data;
import java.time.Instant;
import java.util.UUID;

@Data
public class ComputadorRequest {

    private UUID id;
    private String nome;
    private String ip;
    private String macAddress;
    private Integer idUnidade;
    private Boolean ativo;
    private Instant criadoEm;
    private Instant atualizadoEm;
}
