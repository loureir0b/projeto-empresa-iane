package com.bruna.prj.controllers;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.bruna.prj.entities.Setores;
import com.bruna.prj.service.SetoresService;

@RestController
@RequestMapping("/setores")
public class SetoresControllers {
		private final SetoresService setoresservice;

		public SetoresControllers(SetoresService setoresservice) {
			this.setoresservice = setoresservice;
		}
		
		@PostMapping("/salvar")
		public Setores criarSetores(@RequestBody Setores setores) {
			return setoresservice.salvarSetores(setores);
		}
	
		@GetMapping("/{id}")
		public Setores buscaSetoresPorId(@PathVariable Long id) {
			return setoresservice.getSetoresById(id);
		}
		
		@GetMapping("/listar")
		public List<Setores> listarTodosSetores() {
			return setoresservice.getAllSetores();
		}	
		
	}

