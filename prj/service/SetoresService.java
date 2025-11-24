package com.bruna.prj.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bruna.prj.entities.Setores;
import com.bruna.prj.repositories.SetoresRepositories;

@Service
public class SetoresService {
		   private final SetoresRepositories setoresrepositories;
		   
		   
		   @Autowired
		   public SetoresService(SetoresRepositories setoresrepositories) {
				this.setoresrepositories = setoresrepositories;     
			}
		   
		   public Setores getSetoresById(Long id) {
				return setoresrepositories.findById(id).orElse(null); 
			}
			
			public List<Setores> getAllSetores() {
				return setoresrepositories.findAll();  
			}	
			
			public Setores salvarSetores(Setores setores) {
				return setoresrepositories.save(setores); 
			}
		}

	
	

