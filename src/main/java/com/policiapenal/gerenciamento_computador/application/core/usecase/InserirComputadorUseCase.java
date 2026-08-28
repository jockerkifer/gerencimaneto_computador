package com.policiapenal.gerenciamento_computador.application.core.usecase;

import com.policiapenal.gerenciamento_computador.application.core.domain.Computador;
import com.policiapenal.gerenciamento_computador.application.core.exception.IpComputadorExistenteException;
import com.policiapenal.gerenciamento_computador.application.core.exception.MacComputadorExistenteException;
import com.policiapenal.gerenciamento_computador.application.ports.in.InserirComputadorInputPort;
import com.policiapenal.gerenciamento_computador.application.ports.out.BuscarComputadorPorIpOutputPort;
import com.policiapenal.gerenciamento_computador.application.ports.out.BuscarComputadorPorMacAddressOutputPort;
import com.policiapenal.gerenciamento_computador.application.ports.out.InserirComputadorOutputPort;

public class InserirComputadorUseCase implements InserirComputadorInputPort {


    private final InserirComputadorOutputPort inserirComputadorOutputPort;
    private final BuscarComputadorPorIpOutputPort buscarComputadorPorIpOutputPort;
    private final BuscarComputadorPorMacAddressOutputPort buscarComputadorPorMacAddressOutputPort;

    public InserirComputadorUseCase(InserirComputadorOutputPort inserirComputadorOutputPort,
                                    BuscarComputadorPorIpOutputPort buscarComputadorPorIpOutputPort,
                                    BuscarComputadorPorMacAddressOutputPort buscarComputadorPorMacAddressOutputPort)
    {
        this.inserirComputadorOutputPort = inserirComputadorOutputPort;
        this.buscarComputadorPorIpOutputPort = buscarComputadorPorIpOutputPort;
        this.buscarComputadorPorMacAddressOutputPort = buscarComputadorPorMacAddressOutputPort;
    }

    @Override
    public Computador salvarDados(Computador computador) {
        if(buscarComputadorPorIpOutputPort.existsByIp(computador.ip())){
            throw  new IpComputadorExistenteException(computador.ip());
        }else if (buscarComputadorPorMacAddressOutputPort.existsByMac(computador.macAddress())){
            throw  new MacComputadorExistenteException(computador.macAddress());
        }
        return inserirComputadorOutputPort.salvarDados(computador);
    }
}
