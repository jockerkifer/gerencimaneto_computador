package com.policiapenal.gerenciamento_computador.config;

import com.policiapenal.gerenciamento_computador.adapter.out.ListaPorIpComputadorAdapter;
import com.policiapenal.gerenciamento_computador.application.core.usecase.ListaPorIpComputadorUseCase;
import com.policiapenal.gerenciamento_computador.application.ports.out.BuscarComputadorPorIpOutputPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ListaPorIpComputadorConfig {

    @Bean
    public ListaPorIpComputadorUseCase listaPorIpComputadorUseCase(ListaPorIpComputadorAdapter listaPorIpComputadorAdapter,
                                                                   BuscarComputadorPorIpOutputPort buscarComputadorPorIpOutputPort){
        return new ListaPorIpComputadorUseCase(listaPorIpComputadorAdapter,buscarComputadorPorIpOutputPort);
    }
}
