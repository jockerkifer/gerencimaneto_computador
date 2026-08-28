package com.policiapenal.gerenciamento_computador.application.core.exception;

public class IpComputadorExistenteException extends  RuntimeException{

    public IpComputadorExistenteException(String ip){
        super(ip +" já existe,favor cadastrar outro!");
    }
}
