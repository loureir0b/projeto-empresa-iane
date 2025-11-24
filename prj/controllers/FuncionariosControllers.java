package com.bruna.prj.controllers;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.bruna.prj.entities.Funcionarios;
import com.bruna.prj.service.FuncionariosService;



@RestController
@RequestMapping("/funcionarios")
public class FuncionariosControllers {
	private final FuncionariosService funcionariosservice;

	public FuncionariosControllers(FuncionariosService funcionariosservice) {
		this.funcionariosservice = funcionariosservice;
	}
	
	@PostMapping("/salvar")
	public Funcionarios criarFuncionarios(@RequestBody Funcionarios funcionarios) {
		return funcionariosservice.salvarFuncionarios(funcionarios);
	}
	
	@GetMapping("/{id}")
	public Funcionarios buscaFuncionariosPorId(@PathVariable Long id) {
		return funcionariosservice.getFuncionariosById(id);
	}
	
	@GetMapping("/listar")
	public List<Funcionarios> listarTodosFuncionarios() {
		return funcionariosservice.getAllFuncionarios();
	}	
	
}
	
