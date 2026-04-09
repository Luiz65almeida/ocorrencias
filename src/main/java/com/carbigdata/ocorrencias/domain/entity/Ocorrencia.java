package com.carbigdata.ocorrencias.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;
import com.carbigdata.ocorrencias.enums.StatusOcorrencia;

@Entity
@Table(name = "ocorrencia")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ocorrencia {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "cod_ocorrencia")
  private Long codOcorrencia;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "cod_cliente", nullable = false)
  private Cliente cliente;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "cod_endereco", nullable = false)
  private Endereco endereco;

  @Column(name = "dta_ocorrencia", nullable = false)
  private LocalDateTime dtaOcorrencia;

  @Enumerated(EnumType.STRING)
  @Column(name = "sta_ocorrencia", nullable = false)
  private StatusOcorrencia staOcorrencia;

  @OneToMany(mappedBy = "ocorrencia", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  private List<FotoOcorrencia> fotos;

  @PrePersist
  public void prePersist() {
    this.dtaOcorrencia = LocalDateTime.now();
    this.staOcorrencia = StatusOcorrencia.ATIVA;
  }
}