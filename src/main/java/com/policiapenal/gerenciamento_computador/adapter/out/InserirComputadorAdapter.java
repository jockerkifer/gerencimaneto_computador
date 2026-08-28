package com.policiapenal.gerenciamento_computador.adapter.out;

import com.policiapenal.gerenciamento_computador.adapter.out.entity.ComputadorEntity;
import com.policiapenal.gerenciamento_computador.adapter.out.mapper.ComputadorMapper;
import com.policiapenal.gerenciamento_computador.adapter.out.repository.ComputadorRepository;
import com.policiapenal.gerenciamento_computador.application.core.domain.Computador;
import com.policiapenal.gerenciamento_computador.application.ports.out.BuscarComputadorPorIpOutputPort;
import com.policiapenal.gerenciamento_computador.application.ports.out.BuscarComputadorPorMacAddressOutputPort;
import com.policiapenal.gerenciamento_computador.application.ports.out.InserirComputadorOutputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InserirComputadorAdapter implements InserirComputadorOutputPort, BuscarComputadorPorIpOutputPort,BuscarComputadorPorMacAddressOutputPort {


    private final ComputadorRepository computadorRepository;
    private final ComputadorMapper computadorMapper;



    @Override
    public boolean existsByIp(String ip) {
        return computadorRepository.existsByIp(ip);
    }

    @Override
    public boolean existsByMac(String mac) {
        return computadorRepository.existsByMacAddress(mac);
    }

    @Override
    public Computador salvarDados(Computador computador) {
        ComputadorEntity computadorEnt = computadorMapper.paraComputadorEntity(computador);
        ComputadorEntity computadorSalvo = computadorRepository.save(computadorEnt);
        return computadorMapper.paraComputador(computadorSalvo);
    }


}
