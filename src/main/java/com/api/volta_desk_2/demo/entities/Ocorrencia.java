package com.api.volta_desk_2.demo.entities;

import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import com.api.volta_desk_2.demo.entities.enums.StatusOcorrencia;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "ocorrencia")
public class Ocorrencia implements Serializable {
private static final long serialVersionUID = 1L;

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String titulo;
private String descricao;
private String localizacao;
private Instant dataAbertura;
private Instant dataFechamento;

@Enumerated(EnumType.STRING)
private StatusOcorrencia status;

@ManyToMany
@JoinTable(
name = "funcionario_ocorrencia",
joinColumns = @JoinColumn(name = "id_ocorrencia"),
inverseJoinColumns = @JoinColumn(name = "id_funcionario")
)
private Set<Funcionario> funcionarios = new HashSet<>();

@ManyToMany
@JoinTable(
name = "ocorrencia_moto",
joinColumns = @JoinColumn(name = "id_ocorrencia"),
inverseJoinColumns = @JoinColumn(name = "id_moto")
)
private Set<Moto> motos = new HashSet<>();

public Ocorrencia() {
}

public Ocorrencia(Long id, String titulo, String descricao, String localizacao, Instant dataAbertura, StatusOcorrencia status) {
this.id = id;
this.titulo = titulo;
this.descricao = descricao;
this.localizacao = localizacao;
this.dataAbertura = dataAbertura;
this.status = status;
}

public Long getId() { return id; }
public void setId(Long id) { this.id = id; }
public String getTitulo() { return titulo; }
public void setTitulo(String titulo) { this.titulo = titulo; }
public String getDescricao() { return descricao; }
public void setDescricao(String descricao) { this.descricao = descricao; }
public String getLocalizacao() { return localizacao; }
public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }
public Instant getDataAbertura() { return dataAbertura; }
public void setDataAbertura(Instant dataAbertura) { this.dataAbertura = dataAbertura; }
public Instant getDataFechamento() { return dataFechamento; }
public void setDataFechamento(Instant dataFechamento) { this.dataFechamento = dataFechamento; }
public StatusOcorrencia getStatus() { return status; }
public void setStatus(StatusOcorrencia status) { this.status = status; }
public Set<Funcionario> getFuncionarios() { return funcionarios; }
public Set<Moto> getMotos() { return motos; }

@Override
public int hashCode() { return Objects.hash(id); }

@Override
public boolean equals(Object obj) {
if (this == obj) return true;
if (obj == null || getClass() != obj.getClass()) return false;
Ocorrencia other = (Ocorrencia) obj;
return Objects.equals(id, other.id);
}
}
