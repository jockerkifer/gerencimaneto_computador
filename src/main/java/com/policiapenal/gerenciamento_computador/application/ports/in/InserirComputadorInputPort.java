package com.policiapenal.gerenciamento_computador.application.ports.in;

import com.policiapenal.gerenciamento_computador.application.core.domain.Computador;

public interface InserirComputadorInputPort {

    Computador salvarDados(Computador computador);

}
