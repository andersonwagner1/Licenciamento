package br.com.prefeitura.licenciamento.service.ws;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.cfg.CoercionInputShape;
import com.fasterxml.jackson.databind.type.LogicalType;

import br.com.prefeitura.licenciamento.config.ObjectMapperConfig;
import br.com.prefeitura.licenciamento.dto.LicencaEntity;
import br.com.prefeitura.licenciamento.dto.SolicitacaoLicencaDTO;
import br.com.prefeitura.licenciamento.main.ESituacao;
import br.com.prefeitura.licenciamento.main.ETipoAcao;
import br.com.prefeitura.licenciamento.model.JucespCnaeProcesso;
import br.com.prefeitura.licenciamento.model.JucespCnaeProcessoId;
import br.com.prefeitura.licenciamento.model.ProtocoloLicenciamento;

import br.com.prefeitura.licenciamento.repository.EmpresaLicenciamentoRepository;
import br.com.prefeitura.licenciamento.repository.ProtocoloJucespCnaeRepository;


/**
 * fase 2 para migrar no processo eletronico
        procedimento para pegar todos os registros que estão com situação AGUARDANDO
        Verificar os cnaes que são de altos ricos
        cadastrar na tabela JUCESP_CNAE
        alterar a situação do registro para aguardan migrar para o processo eletronico
 * 
 */

        @Service
public class TrataCnaeAltoRisco {

    @Autowired private EmpresaLicenciamentoRepository repositoryLincencimaneto;
    @Autowired private ProtocoloJucespCnaeRepository repositoryCnae;
    

    public void iniciarProcedimento() throws SQLException{
        int registro;
        do {
         registro = realizarCargaCnae();
        }while (registro > 0);
    }

   /**
    * Realiza a busca dos CNAes ainda não cadastrado no processo eletronico
    * Lembrando que são apenas cnaes que estão com situação de alto risco
    * e so puxa os dados que são processo de licnecimaento com situação de AGUARDAR
    * @return
    * @throws SQLException
    */
     private int realizarCargaCnae() throws SQLException {
        //CnaeDao dao = new CnaeDao();
        ObjectMapper mapper = new ObjectMapperConfig();
       // mapper.coercionConfigFor(LogicalType.POJO).setCoercion(CoercionInputShape.EmptyString, CoercionAction.AsNull);
        //List<JucespCnaeProcesso> jucepsCnaeProcesso = new ArrayList<JucespCnaeProcesso>();
        int registros = 0;
        try {
            //LISTAR TODOS OS PROCESSO QUE ESTÃO AGUARDANDO A CARGA NO SISTEMA
            //isso é depois de realizar a carga no sistema de VB.NET, pois não encontrei solução para realizar a carga.
        	 //List<ProtocoloLicenciamento> lista = repositoryLincencimaneto.listarLicenciamentoAguardando();
             List<ProtocoloLicenciamento> lista = repositoryLincencimaneto.listarLicenciamentoAguardando(PageRequest.of(0, 1000));
            registros = lista.size();


        	//Pecorre a lisat dos processo que estão na situação de 'AGUARDAR'
            for (ProtocoloLicenciamento aguardando : lista) {
                
                SolicitacaoLicencaDTO solicitacao = mapper.readValue(aguardando.getJson(), SolicitacaoLicencaDTO.class);
                
               // i++;
               // System.out.println("total: " + i + "/"+ lista.size());
               //Se não houve situação marcar como sem informação
                if(solicitacao.getSituacoesSolicitacao()== null){
                    
                    aguardando.setIcSituacao(ESituacao.SEM_INFORMACAO);
                    aguardando.setDsObservacao("Sem situacao");
                    repositoryLincencimaneto.save(aguardando);
                    
                	// dao.alterarSituacao("Sem situacao", aguardando.getId(), ESituacao.SEM_INFORMACAO);
                	 continue;
                }
                
                if(solicitacao.getSituacoesSolicitacao().getSituacaoSolicitacaoEntity().get(0).getDescricao().equals("Inativa") ||
                		solicitacao.getSituacoesSolicitacao().getSituacaoSolicitacaoEntity().get(0).getDescricao().equals("Cancelada")){
                            
                            aguardando.setDsObservacao(solicitacao.getSituacoesSolicitacao().getSituacaoSolicitacaoEntity().get(0).getDescricao());
                            aguardando.setIcSituacao(ESituacao.INATIVO_OU_CANCELADO);
                            repositoryLincencimaneto.save(aguardando);

    //                	 dao.alterarSituacao(solicitacao.getSituacoesSolicitacao().getSituacaoSolicitacaoEntity().get(0).getDescricao(), aguardando[2], ESituacao.INATIVO_OU_CANCELADO);
                	        continue;
                }

                if (solicitacao.getLicencas() == null) {
                    aguardando.setDsObservacao(solicitacao.getSituacoesSolicitacao().getSituacaoSolicitacaoEntity().get(0).getDescricao());
                    aguardando.setIcSituacao(ESituacao.NAO_TEM_LICENCA);
                    repositoryLincencimaneto.save(aguardando);
                   // dao.alterarSituacao(solicitacao.getSituacoesSolicitacao().getSituacaoSolicitacaoEntity().get(0).getDescricao(), aguardando[2], ESituacao.NAO_TEM_LICENCA);
                    continue;
                }
                
                
                //INCIAR A BUSCA DE CNAE DE ALTO RISCO
                boolean temAltoRisco = false;
                //
                
               
                for ( LicencaEntity licenca : solicitacao.getLicencas().getLicencaEntity()) {
                    //System.out.print(solicitacao.getIdSolicitacaoLicenca() +  " Cnae é " + licenca.getRisco().getDescricao().toUpperCase() + " Vigilancia " + licenca.getOrgaoLicenca().getCodigo());
                    if (isAltoRiscoSaude(licenca)) {
                        JucespCnaeProcesso jucespCnaeProcesso = criarProcessoCnae(aguardando.getId(), licenca, solicitacao);
                        repositoryCnae.save(jucespCnaeProcesso);
                        temAltoRisco = true;
                        
                    } /*else{
                        System.out.println(" mas não é alto risco");
                    }*/
                }

                //Quando encontra um cnae de alto risco, eles altera a situação de situação para alto risco
                ESituacao situacao = temAltoRisco ? ESituacao.TEM_ALTO_RISCO : ESituacao.NAO_TEM_ALTO_RISCO;
                    aguardando.setDsObservacao(solicitacao.getSituacoesSolicitacao().getSituacaoSolicitacaoEntity().get(0).getDescricao());
                    aguardando.setIcSituacao(situacao);
                    repositoryLincencimaneto.save(aguardando);
                //dao.alterarSituacao(solicitacao.getSituacoesSolicitacao().getSituacaoSolicitacaoEntity().get(0).getDescricao(), aguardando.getId().toString(), situacao);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return registros;

        
        //new GravarBanco().atualizarDadosEmpresa(jucepsCnaeProcesso);
    }


     /** Verifica se a licença é de alto risco para vigilância sanitária */
   /*  private boolean isAltoRiscoSaude(LicencaEntity licenca) {
        return "ALTO".equals(licenca.getRisco().getDescricao().toUpperCase() && licenca.getOrgaoLicenca().getCodigo().equals("4"));
    }
*/
    private boolean isAltoRiscoSaude(LicencaEntity licenca) {
    return "ALTO".equals(licenca.getRisco().getDescricao().toUpperCase()) 
           && "4".equals(licenca.getOrgaoLicenca().getCodigo());
}


     /** Cria o objeto JucespCnaeProcesso a partir da licença */
    private JucespCnaeProcesso criarProcessoCnae(Integer protocolo, LicencaEntity licenca, SolicitacaoLicencaDTO solicitacao) {
        JucespCnaeProcessoId id = new JucespCnaeProcessoId();
        id.setCdCnae(licenca.getDetalhe().replace("-", "").replace("/", ""));
        id.setIdSolicitacao(protocolo);

        JucespCnaeProcesso processo = new JucespCnaeProcesso();
        processo.setId(id);
        processo.setIcTipoAcao(ETipoAcao.VERIFICAR_ACAO);

        for (  br.com.prefeitura.licenciamento.dto.Cnae cnaeDto : solicitacao.getEstabelecimento().getCnaes().getCnae()) {
            if (Integer.parseInt(cnaeDto.getCodigo()) == Integer.parseInt(id.getCdCnae())) {
                if (cnaeDto.getSelecionadaParaLicenciamento().toUpperCase().equals("TRUE")) {
                    processo.setIcTipoAcao(ETipoAcao.LICENCIADO);
                    
                } else {
                    processo.setIcTipoAcao(ETipoAcao.NAO_LICENCIADO);
                    processo.setDsNumeroProcesso("N/A");
                }
            }
        }
        return processo;
    }
    
}
