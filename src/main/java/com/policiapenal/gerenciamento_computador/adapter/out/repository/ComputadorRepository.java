package com.policiapenal.gerenciamento_computador.adapter.out.repository;

import com.policiapenal.gerenciamento_computador.adapter.out.entity.ComputadorEntity;
import com.policiapenal.gerenciamento_computador.application.core.domain.Computador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ComputadorRepository extends JpaRepository<ComputadorEntity, UUID> {

    boolean existsByIp(String ip);
    boolean existsByMacAddress(String mac);
    List<ComputadorEntity> findByAtivo (boolean ativo);
    Optional<ComputadorEntity> findByIp(String ip);

}
