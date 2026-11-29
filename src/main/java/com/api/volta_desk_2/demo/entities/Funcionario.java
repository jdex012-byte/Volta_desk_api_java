package com.api.volta_desk_2.demo.entities;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "funcionario")
public class Funcionario implements Serializable {
private static final long serialVersionUID = 1L;

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String nome;
private String matricula;
private String especialidade;

@ManyToOne
@JoinColumn(name = "id_chefe")
private Chefe chefe;

@JsonIgnore
@ManyToMany(mappedBy = "funcionarios")
private Set<Ocorrencia> ocorrencias = new HashSet<>();

public Funcionario() {
}

public Funcionario(Long id, String nome, String matricula, String especialidade, Chefe chefe) {
this.id = id;
this.nome = nome;
this.matricula = matricula;
this.especialidade = especialidade;
this.chefe = chefe;
}

public Long getId() { return id; }
public void setId(Long id) { this.id = id; }
public String getNome() { return nome; }
public void setNome(String nome) { this.nome = nome; }
public String getMatricula() { return matricula; }
public void setMatricula(String matricula) { this.matricula = matricula; }
public String getEspecialidade() { return especialidade; }
public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
public Chefe getChefe() { return chefe; }
public void setChefe(Chefe chefe) { this.chefe = chefe; }
public Set<Ocorrencia> getOcorrencias() { return ocorrencias; }

@Override
public int hashCode() { return Objects.hash(id); }

@Override
public boolean equals(Object obj) {
if (this == obj) return true;
if (obj == null || getClass() != obj.getClass()) return false;
Funcionario other = (Funcionario) obj;
return Objects.equals(id, other.id);
}
}
