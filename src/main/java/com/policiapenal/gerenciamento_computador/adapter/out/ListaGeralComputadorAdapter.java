package com.policiapenal.gerenciamento_computador.adapter.out;

import com.policiapenal.gerenciamento_computador.adapter.out.mapper.ComputadorMapper;
import com.policiapenal.gerenciamento_computador.adapter.out.repository.ComputadorRepository;
import com.policiapenal.gerenciamento_computador.application.core.domain.Computador;
import com.policiapenal.gerenciamento_computador.application.ports.out.ListaGeralComputadorOutputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ListaGeralComputadorAdapter implements ListaGeralComputadorOutputPort {

    private final ComputadorRepository computadorRepository;
    private final ComputadorMapper computadorMapper;


    @Override
    public List<Computador> listarComputadores(boolean ativo) {
        return computadorRepository.findByAtivo(ativo).stream().map(computadorMapper::paraComputador).toList() ;
    }
}
