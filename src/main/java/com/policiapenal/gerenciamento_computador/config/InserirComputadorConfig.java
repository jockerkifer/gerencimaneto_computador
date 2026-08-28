package com.policiapenal.gerenciamento_computador.config;

import com.policiapenal.gerenciamento_computador.adapter.out.InserirComputadorAdapter;
import com.policiapenal.gerenciamento_computador.application.core.usecase.InserirComputadorUseCase;
import com.policiapenal.gerenciamento_computador.application.ports.out.BuscarComputadorPorIpOutputPort;
import com.policiapenal.gerenciamento_computador.application.ports.out.BuscarComputadorPorMacAddressOutputPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InserirComputadorConfig {

    @Bean
    public InserirComputadorUseCase inserirComputadorUseCase(InserirComputadorAdapter inserirComputadorAdapter,
                                                             BuscarComputadorPorIpOutputPort buscarComputadorPorIpOutputPort,
                                                             BuscarComputadorPorMacAddressOutputPort buscarComputadorPorMacAddressOutputPort)
    {
        return new InserirComputadorUseCase(inserirComputadorAdapter,buscarComputadorPorIpOutputPort,buscarComputadorPorMacAddressOutputPort);
    }
}
