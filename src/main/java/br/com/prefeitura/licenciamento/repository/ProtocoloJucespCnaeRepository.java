package br.com.prefeitura.licenciamento.repository;

import java.util.Date;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import br.com.prefeitura.licenciamento.model.JucespCnaeProcesso;
import br.com.prefeitura.licenciamento.model.JucespCnaeProcessoId;

@Repository
public interface ProtocoloJucespCnaeRepository extends JpaRepository<JucespCnaeProcesso, JucespCnaeProcessoId> {
    
    // Consultas JPQL (Funcionam se o mapeamento do ID estiver correto)
    @Query("SELECT x FROM JucespCnaeProcesso x WHERE x.id.idSolicitacao = :idLicenciamento AND x.dsNumeroProcesso IS NULL")
    List<JucespCnaeProcesso> listarCnaesAltoRiscoParaRealizarCarga(@Param("idLicenciamento") String idLicenciamento);
            
    @Query("SELECT x FROM JucespCnaeProcesso x WHERE x.id.idSolicitacao = :idLicenciamento")
    List<JucespCnaeProcesso> listarCnaesAltoRiscoMostraTabela(@Param("idLicenciamento") String idLicenciamento);

    @Query("SELECT c FROM JucespCnaeProcesso c WHERE c.dsNumeroProcesso IS NULL ORDER BY c.id.idSolicitacao ASC")
    List<JucespCnaeProcesso> listarCnaesAguardandoParaCarregar();

    // --- QUERIES NATIVAS (Para evitar erros de validação de mapeamento) ---

    @Query(value = "SELECT c.* FROM JUCESP_LICENCIAMENTO_CNAE c " +
                   "INNER JOIN JUCESP_NOVA_LICENCIAMENTO l ON l.ID_SOLICITACAO = c.ID_SOLICITACAO " +
                   "WHERE l.ID_SOLICITACAO < :idSolicitacao " +
                   "AND c.CD_CNAE = :cdCnae " +
                   "AND l.NR_CNPJ = :nrCnpj", nativeQuery = true)
    List<JucespCnaeProcesso> buscarCnaesAnteriores(
        @Param("idSolicitacao") String idSolicitacao, 
        @Param("cdCnae") String cdCnae, 
        @Param("nrCnpj") String nrCnpj // Alterado para String para evitar erros de cast
    );

    @Query(value = "SELECT c.* FROM JUCESP_LICENCIAMENTO_CNAE c " +
                   "INNER JOIN JUCESP_NOVA_LICENCIAMENTO l ON l.ID_SOLICITACAO = c.ID_SOLICITACAO " +
                   "WHERE l.ID_SOLICITACAO < :idSolicitacao " +
                   "AND c.CD_CNAE = :cdCnae " +
                   "AND l.NR_CNPJ = :nrCnpj " +
                   "AND (c.DT_ABERTURA >= :dataCorte OR c.DT_ABERTURA IS NULL) " +
                   "ORDER BY l.ID_SOLICITACAO ASC", nativeQuery = true)
    List<JucespCnaeProcesso> verificarDuplicidade(
        @Param("cdCnae") String cdCnae, 
        @Param("nrCnpj") String nrCnpj, 
        @Param("idSolicitacao") String idSolicitacao,
        @Param("dataCorte") Date dataCorte // ADICIONADO: O parâmetro que estava faltando
    );
}