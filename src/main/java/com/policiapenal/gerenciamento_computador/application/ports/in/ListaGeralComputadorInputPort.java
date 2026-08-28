package com.policiapenal.gerenciamento_computador.application.ports.in;

import com.policiapenal.gerenciamento_computador.application.core.domain.Computador;
import java.util.List;

public interface ListaGeralComputadorInputPort {

    List<Computador> listarComputadores(boolean ativo);
}
