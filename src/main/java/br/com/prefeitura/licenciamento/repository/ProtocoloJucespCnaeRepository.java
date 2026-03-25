package br.com.prefeitura.licenciamento.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.prefeitura.licenciamento.model.JucespCnaeProcesso;
import br.com.prefeitura.licenciamento.model.JucespCnaeProcessoId;

@Repository
public abstract interface ProtocoloJucespCnaeRepository extends JpaRepository<JucespCnaeProcesso, JucespCnaeProcessoId>{
	
	@Query(value = "select x from JucespCnaeProcesso x where x.id.dsProtocoloJucesp = :idLicenciamento AND x.dsNumeroProcesso IS NULL"  )
	public List<JucespCnaeProcesso> listarCnaesAltoRiscoParaRealizarCarga(@Param("idLicenciamento") String idLicenciamento);
			
	@Query(value = "select x from JucespCnaeProcesso x where x.id.dsProtocoloJucesp = :idLicenciamento"  )
	public List<JucespCnaeProcesso> listarCnaesAltoRiscoMostraTabela(@Param("idLicenciamento") String idLicenciamento);


	

	
	
}
