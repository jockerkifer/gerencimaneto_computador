package com.policiapenal.gerenciamento_computador.adapter.in.controller;

import com.policiapenal.gerenciamento_computador.adapter.in.mapper.ComputadorRequestMapper;
import com.policiapenal.gerenciamento_computador.adapter.out.request.ComputadorRequest;
import com.policiapenal.gerenciamento_computador.application.core.domain.Computador;
import com.policiapenal.gerenciamento_computador.application.ports.in.InserirComputadorInputPort;
import com.policiapenal.gerenciamento_computador.application.ports.in.ListaGeralComputadorInputPort;
import com.policiapenal.gerenciamento_computador.application.ports.in.ListaPorIpComputadorInputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/computadores")
@RequiredArgsConstructor
public class ComputadorController {

    private final InserirComputadorInputPort inserirComputadorInputPort;
    private final ListaGeralComputadorInputPort listaGeralComputadorInputPort;
    private final ListaPorIpComputadorInputPort listaPorIpComputadorInputPort;
    private final ComputadorRequestMapper computadorRequestMapper;

    @PostMapping
    public ResponseEntity<Computador> salvarDados(@RequestBody ComputadorRequest computadorRequest){
        Computador computador = computadorRequestMapper.paraComputador(computadorRequest);
        Computador computadorSalvo = inserirComputadorInputPort.salvarDados(computador);
        return ResponseEntity.status(HttpStatus.CREATED).body(computadorSalvo);
    }

    @GetMapping
    public ResponseEntity<List<Computador>> listarComputadores(@RequestParam(value = "ativo", defaultValue = "true") boolean ativo){
        return ResponseEntity.ok(listaGeralComputadorInputPort.listarComputadores(ativo));
    }

    @GetMapping("/{ip}")
    public ResponseEntity<Computador> listarComputadorPorIp(@PathVariable String ip){
        return ResponseEntity.ok(listaPorIpComputadorInputPort.findByIp(ip));
    }
}
