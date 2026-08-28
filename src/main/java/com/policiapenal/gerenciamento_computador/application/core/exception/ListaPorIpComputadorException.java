package com.policiapenal.gerenciamento_computador.application.core.exception;

public class ListaPorIpComputadorException extends RuntimeException {

    public ListaPorIpComputadorException(String ip) {
          super("Ip: "+ip+ " não localizado!!!");
    }
}
