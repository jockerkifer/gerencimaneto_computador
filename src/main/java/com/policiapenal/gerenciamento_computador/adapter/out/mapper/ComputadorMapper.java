package com.policiapenal.gerenciamento_computador.adapter.out.mapper;

import com.policiapenal.gerenciamento_computador.adapter.out.entity.ComputadorEntity;
import com.policiapenal.gerenciamento_computador.application.core.domain.Computador;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ComputadorMapper {

    Computador paraComputador(ComputadorEntity computadorEntity);
    ComputadorEntity paraComputadorEntity(Computador computador);
}
