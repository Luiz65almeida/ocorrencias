package com.carbigdata.ocorrencias.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "cliente")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cliente {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "cod_cliente")
  private Long codCliente;

  @Column(name = "nme_cliente", nullable = false)
  private String nmeCliente;

  @Column(name = "dta_nascimento", nullable = false)
  private LocalDate dtaNascimento;

  @Column(name = "nro_cpf", nullable = false, unique = true)
  private String nroCpf;

  @Column(name = "dta_criacao", nullable = false, updatable = false)
  private LocalDateTime dtaCriacao;

  @PrePersist
  public void prePersist() {
    this.dtaCriacao = LocalDateTime.now();
  }
}