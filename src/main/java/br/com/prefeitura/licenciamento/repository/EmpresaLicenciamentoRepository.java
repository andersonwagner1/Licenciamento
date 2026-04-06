package br.com.prefeitura.licenciamento.repository;

import java.sql.Timestamp;

import java.util.Date;
import java.util.List;


import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.prefeitura.licenciamento.main.ESituacao;
import br.com.prefeitura.licenciamento.model.ProtocoloLicenciamento;

@Repository
public abstract interface EmpresaLicenciamentoRepository extends JpaRepository<ProtocoloLicenciamento, Integer>{
	
		
	@Query(value = "SELECT x FROM ProtocoloLicenciamento x WHERE x.id = :id")
    ProtocoloLicenciamento buscarPorIdDaChave(@Param("id") Integer id);
	
	@Query(value = "select x from ProtocoloLicenciamento x where dtFiltro between CAST(:dtInicial as timestamp) and CAST(:dtFinal as timestamp)"  )
	public List<ProtocoloLicenciamento> listarProtocolos(@Param("dtInicial") Date dtInicial, @Param("dtFinal") Date dtFinal/*
	


	
			@Param("orgao") String orgao, 
			@Param("nrAno") Integer nrAno, 
			@Param("nrProcesso") Long nrProcesso*/);
	@Query(value = "select x from ProtocoloLicenciamento x where nrProtocolo = :nrProtocolo"  )
	public List<ProtocoloLicenciamento> consultaProcessoPorProtocolo(@Param("nrProtocolo") String nrProtocolo);	
	
	@Query(value = "select x from ProtocoloLicenciamento x where nrCnpj = :nrCnpj"  )
	public List<ProtocoloLicenciamento> consultaProcessoPorCnpj(@Param("nrCnpj") String nrCnpj);	
	
	
	@Query(value = "select x from ProtocoloLicenciamento x where dtFiltro between CAST(:dtInicial as timestamp) and CAST(:dtFinal as timestamp) and x.icSituacao =:icSituacao"  )
	public List<ProtocoloLicenciamento> listarProtocolos(@Param("dtInicial") Date dtInicial, @Param("dtFinal") Date dtFinal, @Param("icSituacao") ESituacao situacao);
	
	@Query(value = "select x from ProtocoloLicenciamento x where dtFiltro between CAST(:dtInicial as timestamp) and CAST(:dtFinal as timestamp) and x.icSituacao in ('CONCLUIDO','TEM_ALTO_RISCO')")
	public List<ProtocoloLicenciamento> listarProtocolosQueTemAltoRisco(@Param("dtInicial") Date dtInicial, @Param("dtFinal") Date dtFinal);


	@Query("SELECT MAX(x.dtFiltro) FROM ProtocoloLicenciamento x")
	Timestamp buscarDataMaxima();

	//@Query("SELECT x FROM ProtocoloLicenciamento x WHERE x.icSituacao = 'AGUARDAR'" )
	//public List<ProtocoloLicenciamento> listarLicenciamentoAguardando();

	@Query("SELECT x FROM ProtocoloLicenciamento x WHERE x.icSituacao = 'AGUARDAR'" )
	//@Query("SELECT x FROM ProtocoloLicenciamento x WHERE x.nrProtocolo = 'SPM2630164577'")
	List<ProtocoloLicenciamento> listarLicenciamentoAguardando(Pageable pageable);


	


}
