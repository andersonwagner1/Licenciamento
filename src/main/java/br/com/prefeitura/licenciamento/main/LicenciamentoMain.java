package br.com.prefeitura.licenciamento.main;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;




import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.prefeitura.licenciamento.api.ApiCadastroInteressado;
import br.com.prefeitura.licenciamento.api.ApiCadastroProcesso;
import br.com.prefeitura.licenciamento.config.ObjectMapperConfig;
import br.com.prefeitura.licenciamento.dao.CnaeDao;
import br.com.prefeitura.licenciamento.dao.GravarBanco;
import br.com.prefeitura.licenciamento.dto.SituacaoSolicitacaoEntity;
import br.com.prefeitura.licenciamento.dto.SolicitacaoLicencaDTO;
import br.com.prefeitura.licenciamento.model.Cnae;
import br.com.prefeitura.licenciamento.model.JucespCnaeProcesso;
import br.com.prefeitura.licenciamento.model.JucespCnaeProcessoId;
import br.com.prefeitura.licenciamento.model.ProtocoloLicenciamento;
import br.com.prefeitura.licenciamento.repository.EmpresaLicenciamentoRepository;
import br.com.prefeitura.licenciamento.ws.InscricaoWs;

@Deprecated
public class LicenciamentoMain {

    private final EmpresaLicenciamentoRepository empresaRepo;
    
    
    private final boolean CADASTRAR_PROCESSO_ELETRONICO = false;

    @Autowired
    public LicenciamentoMain(EmpresaLicenciamentoRepository empresaRepo) {
        this.empresaRepo = empresaRepo;
    }

    public LicenciamentoMain() {
        this.empresaRepo = null;
    }
/*
    public static void main(String[] args) {
    	
        try {
        	int i = 0;
        	while(i < 1){
        		LicenciamentoMain app = new LicenciamentoMain();
            	//app.executar();
            	System.out.println("Processo concluído com sucesso.");
            	i++;
        	}
        } catch (Exception ex) {
            ex.printStackTrace();
            System.err.println("Erro: " + ex.getMessage());
        }
        
    }*/

    /** Lista protocolos no intervalo de datas informado */
    public List<ProtocoloLicenciamento> realizarCarga(Date inicio, Date fim) throws IOException {
        return empresaRepo.listarProtocolos(inicio, fim);
    }

    /** Executa toda a rotina principal */
    public void executar() throws SQLException, IOException, InterruptedException {
        realizarCargaCnae(); // metodo para realizar a alteração da sistuação do cnae 
        System.out.println("fINALIZADO");
        //cadastrarProcesso(); // realizar o cadastro automtiaco LEMBREAR DE MARCAR COMO TRUE O CADASTRAR_PROCESSO_ELETRONICO
    }
    
    /** Carrega e verifica CNAEs aguardando carga */
    private void realizarCargaCnae() throws SQLException {
        CnaeDao dao = new CnaeDao();
        ObjectMapper mapper = new ObjectMapperConfig();
        List<JucespCnaeProcesso> jucepsCnaeProcesso = new ArrayList<>();

        try {
            //LISTAR TODOS OS PROCESSO QUE ESTÃO AGUARDANDO A CARGA NO SISTEMA
            //isso é depois de realizar a carga no sistema de VB.NET, pois não encontrei solução para realizar a carga.
        	List<String[]> lista = dao.listarSolicitacaoesAguardandoCarga();
        	//int i = 0;
            for (String[] aguardando : lista) {
                SolicitacaoLicencaDTO solicitacao = mapper.readValue(aguardando[1], SolicitacaoLicencaDTO.class);
               // i++;
               // System.out.println("total: " + i + "/"+ lista.size());
               //Se não houve situação marcar como sem informação
                if(solicitacao.getSituacoesSolicitacao()== null){
                	 dao.alterarSituacao("Sem situacao", aguardando[2], ESituacao.SEM_INFORMACAO);
                	 continue;
                }
                
                if(solicitacao.getSituacoesSolicitacao().getSituacaoSolicitacaoEntity().get(0).getDescricao().equals("Inativa") ||
                		solicitacao.getSituacoesSolicitacao().getSituacaoSolicitacaoEntity().get(0).getDescricao().equals("Cancelada")){
                	 dao.alterarSituacao(solicitacao.getSituacoesSolicitacao().getSituacaoSolicitacaoEntity().get(0).getDescricao(), aguardando[2], ESituacao.INATIVO_OU_CANCELADO);
                	 continue;
                }

                if (solicitacao.getLicencas() == null) {
                    dao.alterarSituacao(solicitacao.getSituacoesSolicitacao().getSituacaoSolicitacaoEntity().get(0).getDescricao(), aguardando[2], ESituacao.NAO_TEM_LICENCA);
                    continue;
                }
                
                
                
                boolean temAltoRisco = false;
                for ( SituacaoSolicitacaoEntity licenca : solicitacao.getSituacoesSolicitacao().getSituacaoSolicitacaoEntity()) {
                    if (isAltoRiscoSaude(licenca)) {
                        JucespCnaeProcesso jucespCnaeProcesso = criarProcessoCnae(Integer.parseInt(aguardando[2]), licenca, solicitacao);
                        jucepsCnaeProcesso.add(jucespCnaeProcesso);
                        temAltoRisco = true;
                    }
                }

                ESituacao situacao = temAltoRisco ? ESituacao.TEM_ALTO_RISCO : ESituacao.NAO_TEM_ALTO_RISCO;
                dao.alterarSituacao(solicitacao.getSituacoesSolicitacao().getSituacaoSolicitacaoEntity().get(0).getDescricao(), aguardando[2], situacao);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        new GravarBanco().atualizarDadosEmpresa(jucepsCnaeProcesso);
    }

    /** Verifica se a licença é de alto risco para vigilância sanitária */
    private boolean isAltoRiscoSaude(SituacaoSolicitacaoEntity licenca) {
        return "Alto".equals(licenca.getDescricao()) && licenca.getCodigo().equals("4");
    }

    /** Cria o objeto JucespCnaeProcesso a partir da licença */
    private JucespCnaeProcesso criarProcessoCnae(Integer protocolo, SituacaoSolicitacaoEntity licenca, SolicitacaoLicencaDTO solicitacao) {
        JucespCnaeProcessoId id = new JucespCnaeProcessoId();
        id.setCdCnae(licenca.getDescricao().replace("-", "").replace("/", ""));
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

    /** Cadastra interessados com base em JSON */
    private void cadastrarInteressados(String json) throws IOException, InterruptedException {
        ApiCadastroInteressado api = new ApiCadastroInteressado();
        InscricaoWs ws = new InscricaoWs();
        ObjectMapper mapper = new ObjectMapperConfig();

        SolicitacaoLicencaDTO solicitacao = mapper.readValue(json, SolicitacaoLicencaDTO.class);
        String[] dadosExtras = ws.consultaEmpresaAbacoPorCnpj(solicitacao.getCNPJ());

        api.cadastrarInteressado(solicitacao, dadosExtras);
    }

    /** Cadastra processos para CNAEs de alto risco */
    private boolean cadastrarProcesso() throws IOException, InterruptedException {
        GravarBanco banco = new GravarBanco();
        ApiCadastroProcesso api = new ApiCadastroProcesso();
        InscricaoWs ws = new InscricaoWs();
        ObjectMapper mapper = new ObjectMapperConfig();

        
        List<JucespCnaeProcesso> cnaesAgurdandoParaGerar = banco.listarCnaesAguardandoParaCarregar();
        for (JucespCnaeProcesso processoCnae : cnaesAgurdandoParaGerar) {
            ProtocoloLicenciamento protocolo = banco.consultaSolicitacaoPorSituacao(processoCnae.getId().getIdSolicitacao());
            SolicitacaoLicencaDTO solicitacao = mapper.readValue(protocolo.getJson(), SolicitacaoLicencaDTO.class);

            String[] dadosExtras = ws.consultaEmpresaAbacoPorCnpj(solicitacao.getCNPJ());
            Cnae cnae = obterOuCriarCnae(banco, solicitacao, processoCnae.getId().getCdCnae());
            
            
            List<JucespCnaeProcesso> historico = banco.verificarSeHouveRegistroCnaeSolicitado(processoCnae.getId().getCdCnae(), solicitacao.getCNPJ(), protocolo.getId());
            ETipoAcao acao = historico.isEmpty() ? ETipoAcao.INCLUSAO : ETipoAcao.RENOVACAO;
            protocolo.setIcAcao(acao);
            processoCnae.setIcTipoAcao(acao);
            
            
            ///Verifica se existe utplicada em menos de dois anos
            //verifica se não existe outro protocolo cnae aberto
            List<JucespCnaeProcesso> existeProtocoloJaAberto = banco.verificarSeHouveAlgumaOutraSolicitacaoComMesmoCnae(processoCnae.getId().getCdCnae(), solicitacao.getCNPJ(), protocolo.getId());
            
            
            if(existeProtocoloJaAberto.size() > 0){
            	processoCnae.setIcTipoAcao(ETipoAcao.DUPLICADO);
            	processoCnae.setDsNumeroProcesso(existeProtocoloJaAberto.get(0).getDsNumeroProcesso() == null ? protocolo.getNrProtocolo() : existeProtocoloJaAberto.get(0).getId().getIdSolicitacao() + " - " + existeProtocoloJaAberto.get(0).getDsNumeroProcesso());
            	banco.salva(protocolo); //lembrando que o processoCnae esta na memoria;
            	continue;
            }
            
            //--------
            // fi para teste para ver se pode começar a cadastra ou não, a função do sistema é apenar pararealizar a consulta no sistema antes de cadastrar
            if(CADASTRAR_PROCESSO_ELETRONICO){
            	String[] numeroProcesso = api.cadastrarProcessoVigilancia(
            			historico.isEmpty(),
            			solicitacao.getProtocoloViabilidade(),
            			montarEnderecoViabilidade(solicitacao),
            			solicitacao.getCNPJ(),
            			dadosExtras[2],
            			cnae.getCdCnae(),
            			cnae.getDsDescricao(),
            			solicitacao.getSolicitante().getTelefone().toString(),
            			solicitacao.getSolicitante().getEmail());

            	if ("CADASTRAR".equals(numeroProcesso[0])) {
            		
            		String[] emails = solicitacao.getSolicitante().getTelefone().toString().split("|");
            		
            		String email = emails.length == 2 ? emails[0] : emails[1];
            		
            		cadastrarInteressados(protocolo.getJson());
            		numeroProcesso = api.cadastrarProcessoVigilancia(
            				historico.isEmpty(),
            				solicitacao.getProtocoloViabilidade(),
            				montarEnderecoViabilidade(solicitacao),
            				solicitacao.getCNPJ(),
            				dadosExtras[2],
            				cnae.getCdCnae(),
            				cnae.getDsDescricao(),
            				solicitacao.getSolicitante().getTelefone().toString().split("|")[1],
                			solicitacao.getSolicitante().getEmail());
            	}

            	processoCnae.setDsNumeroProcesso(numeroProcesso[0]);
            	processoCnae.setDtAbertura(new Date());
            }
            banco.salva(protocolo);
        }
        return false;
    }

    /** Monta o endereço completo da viabilidade */
     private String montarEnderecoViabilidade(SolicitacaoLicencaDTO solicitacao) {
        return solicitacao.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().get(0).getTipoLogradouro().getDescricao() + " " +
               solicitacao.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().get(0).getLogradouro() + ", " +
               solicitacao.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().get(0).getNumero() + " - " +
               solicitacao.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().get(0).getBairro() + " " +
               solicitacao.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().get(0).getMunicipio().getDescricao();
    }

    /** Obtém CNAE existente ou cria novo caso não encontrado */
    private Cnae obterOuCriarCnae(GravarBanco banco, SolicitacaoLicencaDTO solicitacao, String cdCnae) {
        Cnae cnae = banco.consultarCnaePorId(cdCnae);
        if (cnae == null) {
            for (br.com.prefeitura.licenciamento.dto.Cnae dto : solicitacao.getEstabelecimento().getCnaes().getCnae()) {
                if (dto.getCodigo().equals(cdCnae)) {
                    cnae = new Cnae();
                    cnae.setCdCnae(dto.getCodigo().toString());
                    cnae.setDsDescricao(dto.getDescricao().toUpperCase());
                    banco.salva(cnae);
                    break;
                }
            }
        }
        return cnae != null ? cnae : banco.consultarCnaePorId(cdCnae);
    }

	
}