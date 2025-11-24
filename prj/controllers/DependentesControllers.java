package com.bruna.prj.controllers;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.bruna.prj.entities.Dependentes;
import com.bruna.prj.service.DependentesService;


@RestController
@RequestMapping("/dependentes")
public class DependentesControllers {
	private final DependentesService dependentesservice;
	
	public DependentesControllers(DependentesService dependentesservice) {
		this.dependentesservice = dependentesservice;
	}
	
	@GetMapping("/home")
	public String paginaInicial() {
		return "index";
	}
	
	@PostMapping("/salvar")
	public Dependentes criarDependentes(@RequestBody Dependentes dependentes) {
		return dependentesservice.salvarDependentes(dependentes);
	}
	
	@GetMapping("/{id}")
	public Dependentes buscaDependentesPorId(@PathVariable Long id) {
		return dependentesservice.getDependentesById(id);
	}
	
	@GetMapping("/listar")
	public List<Dependentes> listarTodosDependentes() {
		return dependentesservice.getAllDependentes();
	}	
	
}

