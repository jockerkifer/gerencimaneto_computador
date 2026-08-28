package com.policiapenal.gerenciamento_computador.config;

import com.policiapenal.gerenciamento_computador.adapter.out.ListaGeralComputadorAdapter;
import com.policiapenal.gerenciamento_computador.application.core.usecase.ListaGeralComputadorUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ListaGeralComputadorConfig {

    @Bean
    public ListaGeralComputadorUseCase listaGeralComputadorUseCase(ListaGeralComputadorAdapter listaGeralComputadorAdapter){
        return new ListaGeralComputadorUseCase(listaGeralComputadorAdapter);
    }
}
