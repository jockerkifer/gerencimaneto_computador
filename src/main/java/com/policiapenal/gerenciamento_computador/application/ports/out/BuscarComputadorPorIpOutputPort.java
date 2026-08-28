package com.policiapenal.gerenciamento_computador.application.ports.out;

public interface BuscarComputadorPorIpOutputPort {

    boolean existsByIp(String ip);
}
