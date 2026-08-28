package com.policiapenal.gerenciamento_computador.application.ports.out;

import com.policiapenal.gerenciamento_computador.application.core.domain.Computador;
import java.util.List;

public interface ListaGeralComputadorOutputPort {

    List<Computador> listarComputadores(boolean ativo);
}
