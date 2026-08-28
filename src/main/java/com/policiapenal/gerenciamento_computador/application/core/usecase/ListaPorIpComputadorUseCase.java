package com.policiapenal.gerenciamento_computador.application.core.usecase;

import com.policiapenal.gerenciamento_computador.application.core.domain.Computador;
import com.policiapenal.gerenciamento_computador.application.core.exception.ListaPorIpComputadorException;
import com.policiapenal.gerenciamento_computador.application.ports.in.ListaPorIpComputadorInputPort;
import com.policiapenal.gerenciamento_computador.application.ports.out.BuscarComputadorPorIpOutputPort;
import com.policiapenal.gerenciamento_computador.application.ports.out.ListaPorIpComputadorOutputPort;

public class ListaPorIpComputadorUseCase implements ListaPorIpComputadorInputPort {

    private final ListaPorIpComputadorOutputPort listaPorIpComputadorOutputPort;


    public ListaPorIpComputadorUseCase(ListaPorIpComputadorOutputPort listaPorIpComputadorOutputPort,
                                       BuscarComputadorPorIpOutputPort buscarComputadorPorIpOutputPort)
    {
        this.listaPorIpComputadorOutputPort = listaPorIpComputadorOutputPort;

    }

    @Override
    public Computador findByIp(String ip) {
       return listaPorIpComputadorOutputPort.findByIp(ip).orElseThrow(()-> new ListaPorIpComputadorException(ip));
    }


}
