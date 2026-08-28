package com.policiapenal.gerenciamento_computador.adapter.in.mapper;

import com.policiapenal.gerenciamento_computador.adapter.out.request.ComputadorRequest;
import com.policiapenal.gerenciamento_computador.application.core.domain.Computador;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ComputadorRequestMapper {

    Computador paraComputador(ComputadorRequest computadorRequest);
    ComputadorRequest paraComputadorRequest(Computador computador);
}
