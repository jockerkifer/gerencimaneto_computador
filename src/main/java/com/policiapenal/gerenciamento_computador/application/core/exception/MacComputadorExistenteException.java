package com.policiapenal.gerenciamento_computador.application.core.exception;

public class MacComputadorExistenteException extends RuntimeException {

    public MacComputadorExistenteException(String mac){
        super("MacAddress " +mac+ "existente!!!!");
    }
}
