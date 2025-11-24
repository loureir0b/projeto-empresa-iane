package com.bruna.prj.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bruna.prj.entities.Funcionarios;

public interface FuncionariosRepositories extends JpaRepository<Funcionarios, Long> {
	
}


