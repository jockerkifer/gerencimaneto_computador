package com.policiapenal.gerenciamento_computador.application.ports.out;

import com.policiapenal.gerenciamento_computador.application.core.domain.Computador;

import java.awt.*;

public interface InserirComputadorOutputPort {

    Computador salvarDados(Computador computador);
}
