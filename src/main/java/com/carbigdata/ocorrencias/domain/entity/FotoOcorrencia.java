package com.carbigdata.ocorrencias.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "foto_ocorrencia")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FotoOcorrencia {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "cod_foto_ocorrencia")
  private Long codFotoOcorrencia;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "cod_ocorrencia", nullable = false)
  private Ocorrencia ocorrencia;

  @Column(name = "dta_criacao", nullable = false, updatable = false)
  private LocalDateTime dtaCriacao;

  @Column(name = "dsc_path_bucket", nullable = false)
  private String dscPathBucket;

  @Column(name = "dsc_hash", nullable = false)
  private String dscHash;

  @PrePersist
  public void prePersist() {
    this.dtaCriacao = LocalDateTime.now();
  }
}