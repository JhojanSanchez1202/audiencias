package com.lumy.audiencias.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Table("clientes")
@NoArgsConstructor
@AllArgsConstructor
public class Clientes implements Persistable<Long> {

  @Id
  private Long clienteId;

  private Long clientePadre;
  private Long tpClienteId;
  private String tpDocumentoId;
  private String clienteIdentificacion;
  private String clienteNombres;
  private String clienteApellidos;
  private String clienteTelefono;
  private String clienteDireccion;

  public Clientes(
    long clientePadre,
    long tpClienteId,
    String tpDocumentoId,
    String clienteIdentificacion,
    String clienteNombres,
    String clienteApellidos,
    String clienteTelefono,
    String clienteDireccion
  ) {
    this.clientePadre = clientePadre;
    this.tpClienteId = tpClienteId;
    this.tpDocumentoId = tpDocumentoId;
    this.clienteIdentificacion = clienteIdentificacion;
    this.clienteNombres = clienteNombres;
    this.clienteApellidos = clienteApellidos;
    this.clienteTelefono = clienteTelefono;
    this.clienteDireccion = clienteDireccion;
  }

  public Clientes(
    String clienteNombres,
    String clienteApellidos,
    String clienteTelefono,
    String clienteDireccion
  ) {
    this.clienteNombres = clienteNombres;
    this.clienteApellidos = clienteApellidos;
    this.clienteTelefono = clienteTelefono;
    this.clienteDireccion = clienteDireccion;
  }



  @Transient
  @JsonIgnore
  private boolean isNew = true;

  @Override
  public Long getId() {
    return this.clienteId;
  }

  @Override
  public boolean isNew() {
    return this.isNew;
  }

  public void setNew(boolean isNew) {
    this.isNew = isNew;
  }
}
