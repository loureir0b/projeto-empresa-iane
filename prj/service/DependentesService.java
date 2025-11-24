package com.bruna.prj.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bruna.prj.entities.Dependentes;
import com.bruna.prj.repositories.DependentesRepositories;


@Service
public class DependentesService {
	 private final DependentesRepositories dependentesrepositories;
	 
	@Autowired
	 public DependentesService(DependentesRepositories dependentesrepositories) {
			this.dependentesrepositories = dependentesrepositories;  
	 }
	   
	   public Dependentes getDependentesById(Long id) {
			return dependentesrepositories.findById(id).orElse(null);  
		}
	   
		public List<Dependentes> getAllDependentes() {
			return dependentesrepositories.findAll();  
		}	
		
		public Dependentes salvarDependentes(Dependentes dependentes) {
			return dependentesrepositories.save(dependentes);
			
			
}
}
