package com.policiapenal.gerenciamento_computador.adapter.out;

import com.policiapenal.gerenciamento_computador.adapter.out.entity.ComputadorEntity;
import com.policiapenal.gerenciamento_computador.adapter.out.mapper.ComputadorMapper;
import com.policiapenal.gerenciamento_computador.adapter.out.repository.ComputadorRepository;
import com.policiapenal.gerenciamento_computador.application.core.domain.Computador;
import com.policiapenal.gerenciamento_computador.application.core.exception.ListaPorIpComputadorException;
import com.policiapenal.gerenciamento_computador.application.ports.out.ListaPorIpComputadorOutputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ListaPorIpComputadorAdapter implements ListaPorIpComputadorOutputPort {

    private final ComputadorRepository computadorRepository;
    private final ComputadorMapper computadorMapper;

    @Override
    public Optional<Computador> findByIp(String ip) {
        return computadorRepository.findByIp(ip).map(computadorMapper::paraComputador);
    }

}
