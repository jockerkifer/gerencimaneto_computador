package com.policiapenal.gerenciamento_computador.adapter.out.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.util.UUID;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "computador")
public class ComputadorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "ip")
    private String ip;

    @Column(name = "mac_Address")
    private String macAddress;

    @Column(name = "id_Unidade")
    private Integer idUnidade;

    @Column(name = "ativo", nullable = false, columnDefinition = "boolean default true")
    private Boolean ativo = true;

    @Column(name = "criado_Em", nullable = false)
    private Instant criadoEm;

    @Column(name = "atualizado_Em", nullable = false)
    private Instant atualizadoEm;

    @PrePersist
    public void prePersist() {
        if (this.ativo == null) {
            this.ativo = true;
        }
        Instant agora = Instant.now();
        if(this.criadoEm ==null){
            this.criadoEm=agora;
        }
        if (this.atualizadoEm ==null){
            this.atualizadoEm = agora;
        }
    }
    @PreUpdate
    public  void PreUpdate(){
        this.atualizadoEm = Instant.now();
    }
}