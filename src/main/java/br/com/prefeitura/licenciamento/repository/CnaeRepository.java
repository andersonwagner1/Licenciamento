package br.com.prefeitura.licenciamento.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.prefeitura.licenciamento.model.Cnae;

@Repository
public abstract interface CnaeRepository extends JpaRepository<Cnae, String>{
	
	
			
	
	
}
