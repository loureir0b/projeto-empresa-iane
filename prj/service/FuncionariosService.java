package com.bruna.prj.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bruna.prj.entities.Funcionarios;
import com.bruna.prj.repositories.FuncionariosRepositories;


@Service
public class FuncionariosService {
   private final FuncionariosRepositories funcionariosrepositories;
   
   @Autowired
   public FuncionariosService(FuncionariosRepositories funcionariosrepositories) {
		this.funcionariosrepositories = funcionariosrepositories;     // construindo as classes 
	}
   
   public Funcionarios getFuncionariosById(Long id) {
		return funcionariosrepositories.findById(id).orElse(null);  // busca o funcionário no banco pelo ID.
	}
	
	public List<Funcionarios> getAllFuncionarios() {
		return funcionariosrepositories.findAll();  // retorna os registros que tem na tabela 
	}	
	
	public Funcionarios salvarFuncionarios(Funcionarios funcionarios) {
		return funcionariosrepositories.save(funcionarios); // Salva ou atualiza um funcionário no banco.
	}
}
