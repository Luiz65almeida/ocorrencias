package com.carbigdata.ocorrencias.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "usuario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "cod_usuario")
  private Long codUsuario;

  @Column(name = "nme_usuario", nullable = false, unique = true)
  private String nmeUsuario;

  @Column(name = "dsc_senha", nullable = false)
  private String dscSenha;

  @Column(name = "dta_criacao", nullable = false, updatable = false)
  private LocalDateTime dtaCriacao;

  @PrePersist
  public void prePersist() {
    this.dtaCriacao = LocalDateTime.now();
  }
}