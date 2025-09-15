package com.lumy.audiencias.model;

import java.time.LocalDate;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.relational.core.mapping.Table;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table("clientes_proceso_rama")
public class ClientesProcesoRama {

  @Id
  private Long cProcesoRamaId;

  private String radicadoRama;

  private Long clienteId;

  private String instancia;

  private boolean estadoVigilancia;

  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate fechaCreacionRegistro;

  private Long horario;

  public boolean getEstadoVigilancia() {
    return estadoVigilancia;
  }

  public boolean isEstadoVigilancia() {
    return estadoVigilancia;
  }

  @Transient
  private boolean isNew;

}
