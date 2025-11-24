package com.bruna.prj.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "tb_Setores")
public class Setores {

	
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String nomeS;

public Setores(){
	
}

// atalho ( alt + s) ir em Fields
public Setores(Long id, String nomeS) {
	super();
	this.id = id;
	this.nomeS = nomeS;
}


// atalho (alt + s ) ir em getters
public Long getId() {
	return id;
}

public void setId(Long id) {
	this.id = id;
}

public String getNomeS() {
	return nomeS;
}

public void setNomeS(String nomeS) {
	this.nomeS = nomeS;
}
	

	
	
	
	
	
	
	
}
