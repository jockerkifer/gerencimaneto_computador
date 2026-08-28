package com.policiapenal.gerenciamento_computador.application.core.usecase;

import com.policiapenal.gerenciamento_computador.application.core.domain.Computador;
import com.policiapenal.gerenciamento_computador.application.ports.in.ListaGeralComputadorInputPort;
import com.policiapenal.gerenciamento_computador.application.ports.out.ListaGeralComputadorOutputPort;

import java.util.List;

public class ListaGeralComputadorUseCase implements ListaGeralComputadorInputPort {

    private final ListaGeralComputadorOutputPort listaGeralComputadorOutputPort;

    public ListaGeralComputadorUseCase(ListaGeralComputadorOutputPort listaGeralComputadorOutputPort) {
        this.listaGeralComputadorOutputPort = listaGeralComputadorOutputPort;
    }

    @Override
    public List<Computador> listarComputadores(boolean ativo) {
        return listaGeralComputadorOutputPort.listarComputadores(ativo);
    }
}
