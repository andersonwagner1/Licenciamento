package br.com.prefeitura.licenciamento.repository;

import java.util.Date;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.prefeitura.licenciamento.model.JucepsLicenciamentoLog;


@Repository
public abstract interface LicenciamentoLogRespository extends JpaRepository<JucepsLicenciamentoLog, Date>{
	
	
			
	
	
}
