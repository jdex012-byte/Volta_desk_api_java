package com.api.volta_desk_2.demo.entities;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "chefe")
public class Chefe implements Serializable {
private static final long serialVersionUID = 1L;

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String nome;
private String email;
private String telefone;

@JsonIgnore
@OneToMany(mappedBy = "chefe")
private List<Funcionario> funcionarios = new ArrayList<>();

public Chefe() {
}

public Chefe(Long id, String nome, String email, String telefone) {
this.id = id;
this.nome = nome;
this.email = email;
this.telefone = telefone;
}

public Long getId() { return id; }
public void setId(Long id) { this.id = id; }
public String getNome() { return nome; }
public void setNome(String nome) { this.nome = nome; }
public String getEmail() { return email; }
public void setEmail(String email) { this.email = email; }
public String getTelefone() { return telefone; }
public void setTelefone(String telefone) { this.telefone = telefone; }
public List<Funcionario> getFuncionarios() { return funcionarios; }

@Override
public int hashCode() { return Objects.hash(id); }

@Override
public boolean equals(Object obj) {
if (this == obj) return true;
if (obj == null || getClass() != obj.getClass()) return false;
Chefe other = (Chefe) obj;
return Objects.equals(id, other.id);
}
}
