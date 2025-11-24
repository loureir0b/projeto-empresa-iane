package com.bruna.prj.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_Dependentes")
public class Dependentes {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String nome;
@ManyToOne
private Funcionarios funcionarios;


public Dependentes(){	
}


public Dependentes(Long id, String nome, Funcionarios funcionarios) {
	super();
	this.id = id;
	this.nome = nome;
	this.funcionarios = funcionarios;
}

public Long getId() {
	return id;
}

public void setId(Long id) {
	this.id = id;
}

public String getNome() {
	return nome;
}

public void setNome(String nome) {
	this.nome = nome;
}

public Funcionarios getFuncionarios() {
	return funcionarios;
}

public void setFuncionarios(Funcionarios funcionarios) {
	this.funcionarios = funcionarios;
}
	

  }
