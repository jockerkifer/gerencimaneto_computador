package com.policiapenal.gerenciamento_computador.adapter.in.handler;


import com.policiapenal.gerenciamento_computador.application.core.exception.IpComputadorExistenteException;
import com.policiapenal.gerenciamento_computador.application.core.exception.ListaPorIpComputadorException;
import com.policiapenal.gerenciamento_computador.application.core.exception.MacComputadorExistenteException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IpComputadorExistenteException.class)
    public ResponseEntity<ErroResponse> tratarIpExistente(IpComputadorExistenteException exception){
        ErroResponse erro = new ErroResponse(
                HttpStatus.CONFLICT.value(),
                exception.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(erro);
    }

    @ExceptionHandler(MacComputadorExistenteException.class)
    public ResponseEntity<ErroResponse> tratarMacExistente(MacComputadorExistenteException exception){
        ErroResponse erro = new ErroResponse(
                HttpStatus.CONFLICT.value(),
                exception.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(erro);
    }

    @ExceptionHandler(ListaPorIpComputadorException.class)
    public ResponseEntity<ErroResponse> tratarIpNaoLocalizado(ListaPorIpComputadorException exception){
        ErroResponse erro = new ErroResponse(
                HttpStatus.NOT_FOUND.value(),
                exception.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }
}