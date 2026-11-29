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
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "moto")
public class Moto implements Serializable {
private static final long serialVersionUID = 1L;

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String placa;
private String modelo;
private Integer ano;
private Boolean disponivel;

@JsonIgnore
@ManyToMany(mappedBy = "motos")
private Set<Ocorrencia> ocorrencias = new HashSet<>();

public Moto() {
}

public Moto(Long id, String placa, String modelo, Integer ano, Boolean disponivel) {
this.id = id;
this.placa = placa;
this.modelo = modelo;
this.ano = ano;
this.disponivel = disponivel;
}

public Long getId() { return id; }
public void setId(Long id) { this.id = id; }
public String getPlaca() { return placa; }
public void setPlaca(String placa) { this.placa = placa; }
public String getModelo() { return modelo; }
public void setModelo(String modelo) { this.modelo = modelo; }
public Integer getAno() { return ano; }
public void setAno(Integer ano) { this.ano = ano; }
public Boolean getDisponivel() { return disponivel; }
public void setDisponivel(Boolean disponivel) { this.disponivel = disponivel; }
public Set<Ocorrencia> getOcorrencias() { return ocorrencias; }

@Override
public int hashCode() { return Objects.hash(id); }

@Override
public boolean equals(Object obj) {
if (this == obj) return true;
if (obj == null || getClass() != obj.getClass()) return false;
Moto other = (Moto) obj;
return Objects.equals(id, other.id);
}
}
