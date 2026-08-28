package com.policiapenal.gerenciamento_computador.application.ports.out;

public interface BuscarComputadorPorMacAddressOutputPort {

    boolean existsByMac(String mac);
}
