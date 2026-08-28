package com.policiapenal.gerenciamento_computador.application.ports.out;

import com.policiapenal.gerenciamento_computador.application.core.domain.Computador;

import java.util.Optional;

public interface ListaPorIpComputadorOutputPort {

    Optional<Computador> findByIp(String ip);
}
