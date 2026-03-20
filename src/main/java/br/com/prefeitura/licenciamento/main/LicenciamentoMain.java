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
import br.com.prefeitura.licenciamento.dao.CnaeDao;
import br.com.prefeitura.licenciamento.dao.GravarBanco;
import br.com.prefeitura.licenciamento.dto.CnaeDto;
import br.com.prefeitura.licenciamento.dto.LicencaDto;
import br.com.prefeitura.licenciamento.dto.SolicitacaoLicencaDto;
import br.com.prefeitura.licenciamento.model.Cnae;
import br.com.prefeitura.licenciamento.model.JucespCnaeProcesso;
import br.com.prefeitura.licenciamento.model.JucespCnaeProcessoId;
import br.com.prefeitura.licenciamento.model.ProtocoloLicenciamento;
import br.com.prefeitura.licenciamento.repository.EmpresaLicenciamentoRepository;
import br.com.prefeitura.licenciamento.ws.InscricaoWs;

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

    public static void main(String[] args) {
    	
        try {
        	int i = 0;
        	while(i < 1){
        		LicenciamentoMain app = new LicenciamentoMain();
            	app.executar();
            	System.out.println("Processo concluído com sucesso.");
            	i++;
        	}
        } catch (Exception ex) {
            ex.printStackTrace();
            System.err.println("Erro: " + ex.getMessage());
        }
        
    }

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
        ObjectMapper mapper = new ObjectMapper();
        List<JucespCnaeProcesso> jucepsCnaeProcesso = new ArrayList<>();

        try {
            //LISTAR TODOS OS PROCESSO QUE ESTÃO AGUARDANDO A CARGA NO SISTEMA
            //isso é depois de realizar a carga no sistema de VB.NET, pois não encontrei solução para realizar a carga.
        	List<String[]> lista = dao.listarSolicitacaoesAguardandoCarga();
        	//int i = 0;
            for (String[] aguardando : lista) {
                SolicitacaoLicencaDto solicitacao = mapper.readValue(aguardando[1], SolicitacaoLicencaDto.class);
               // i++;
               // System.out.println("total: " + i + "/"+ lista.size());
               //Se não houve situação marcar como sem informação
                if(solicitacao.getSituacoesSolicitacao()== null){
                	 dao.alterarSituacao("Sem situacao", aguardando[2], ESituacao.SEM_INFORMACAO);
                	 continue;
                }
                
                if(solicitacao.getSituacoesSolicitacao().get(0).getDescricao().equals("Inativa") ||
                		solicitacao.getSituacoesSolicitacao().get(0).getDescricao().equals("Cancelada")){
                	 dao.alterarSituacao(solicitacao.getSituacoesSolicitacao().get(0).getDescricao(), aguardando[2], ESituacao.INATIVO_OU_CANCELADO);
                	 continue;
                }

                if (solicitacao.getLicencas() == null) {
                    dao.alterarSituacao(solicitacao.getSituacoesSolicitacao().get(0).getDescricao(), aguardando[2], ESituacao.NAO_TEM_LICENCA);
                    continue;
                }
                
                
                
                boolean temAltoRisco = false;
                for (LicencaDto licenca : solicitacao.getLicencas()) {
                    if (isAltoRiscoSaude(licenca)) {
                        JucespCnaeProcesso jucespCnaeProcesso = criarProcessoCnae(aguardando[2], licenca, solicitacao);
                        jucepsCnaeProcesso.add(jucespCnaeProcesso);
                        temAltoRisco = true;
                    }
                }

                ESituacao situacao = temAltoRisco ? ESituacao.TEM_ALTO_RISCO : ESituacao.NAO_TEM_ALTO_RISCO;
                dao.alterarSituacao(solicitacao.getSituacoesSolicitacao().get(0).getDescricao(), aguardando[2], situacao);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        new GravarBanco().atualizarDadosEmpresa(jucepsCnaeProcesso);
    }

    /** Verifica se a licença é de alto risco para vigilância sanitária */
    private boolean isAltoRiscoSaude(LicencaDto licenca) {
        return "Alto".equals(licenca.getRisco().getDescricao()) && licenca.getOrgaoLicenca().getCodigo() == 4;
    }

    /** Cria o objeto JucespCnaeProcesso a partir da licença */
    private JucespCnaeProcesso criarProcessoCnae(String protocolo, LicencaDto licenca, SolicitacaoLicencaDto solicitacao) {
        JucespCnaeProcessoId id = new JucespCnaeProcessoId();
        id.setCdCnae(licenca.getDetalhe().replace("-", "").replace("/", ""));
        id.setDsProtocoloJucesp(protocolo);

        JucespCnaeProcesso processo = new JucespCnaeProcesso();
        processo.setId(id);
        processo.setIcTipoAcao(ETipoAcao.VERIFICAR_ACAO);

        for (CnaeDto cnaeDto : solicitacao.getEstabelecimento().getCnaes()) {
            if (cnaeDto.getCodigo() == Integer.parseInt(id.getCdCnae())) {
                if (Boolean.TRUE.equals(cnaeDto.getSelecionadaParaLicenciamento())) {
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
        ObjectMapper mapper = new ObjectMapper();

        SolicitacaoLicencaDto solicitacao = mapper.readValue(json, SolicitacaoLicencaDto.class);
        String[] dadosExtras = ws.consultaEmpresaAbacoPorCnpj(solicitacao.getCnpj());

        api.cadastrarInteressado(solicitacao, dadosExtras);
    }

    /** Cadastra processos para CNAEs de alto risco 
    private boolean cadastrarProcesso() throws IOException, InterruptedException {
        GravarBanco banco = new GravarBanco();
        ApiCadastroProcesso api = new ApiCadastroProcesso();
        InscricaoWs ws = new InscricaoWs();
        ObjectMapper mapper = new ObjectMapper();
        List<JucespCnaeProcesso> cnaesAgurdandoParaGerar = banco.listarCnaesAguardandoParaCarregar();
        for (JucespCnaeProcesso processoCnae : cnaesAgurdandoParaGerar) {
            ProtocoloLicenciamento protocolo = banco.consultaSolicitacaoPorSituacao(processoCnae.getId().getDsProtocoloJucesp());
            SolicitacaoLicencaDto solicitacao = mapper.readValue(protocolo.getJson(), SolicitacaoLicencaDto.class);

            String[] dadosExtras = ws.consultaEmpresaAbacoPorCnpj(solicitacao.getCnpj());
            Cnae cnae = obterOuCriarCnae(banco, solicitacao, processoCnae.getId().getCdCnae());
            
            
            List<JucespCnaeProcesso> historico = banco.verificarSeHouveRegistroCnaeSolicitado(processoCnae.getId().getCdCnae(), solicitacao.getCnpj(), protocolo.getId());
            ETipoAcao acao = historico.isEmpty() ? ETipoAcao.INCLUSAO : ETipoAcao.RENOVACAO;
            protocolo.setIcAcao(acao);
            processoCnae.setIcTipoAcao(acao);
            
            
            ///Verifica se existe utplicada em menos de dois anos
            //verifica se não existe outro protocolo cnae aberto
            List<JucespCnaeProcesso> existeProtocoloJaAberto = banco.verificarSeHouveAlgumaOutraSolicitacaoComMesmoCnae(processoCnae.getId().getCdCnae(), solicitacao.getCnpj(), protocolo.getId());
            
            
            if(existeProtocoloJaAberto.size() > 0){
            	processoCnae.setIcTipoAcao(ETipoAcao.DUPLICADO);
            	processoCnae.setDsNumeroProcesso(existeProtocoloJaAberto.get(0).getDsNumeroProcesso() == null ? protocolo.getNrProtocolo() : existeProtocoloJaAberto.get(0).getId().getDsProtocoloJucesp() + " - " + existeProtocoloJaAberto.get(0).getDsNumeroProcesso());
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
            			solicitacao.getCnpj(),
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
            				solicitacao.getCnpj(),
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
*/
    /** Monta o endereço completo da viabilidade */
  /*   private String montarEnderecoViabilidade(SolicitacaoLicencaDto solicitacao) {
        return solicitacao.getEstabelecimento().getEnderecosViabilidade().get(0).getTipoLogradouro().getDescricao() + " " +
               solicitacao.getEstabelecimento().getEnderecosViabilidade().get(0).getLogradouro() + ", " +
               solicitacao.getEstabelecimento().getEnderecosViabilidade().get(0).getNumero() + " - " +
               solicitacao.getEstabelecimento().getEnderecosViabilidade().get(0).getBairro() + " " +
               solicitacao.getEstabelecimento().getEnderecosViabilidade().get(0).getMunicipio().getDescricao();
    }*/

    /** Obtém CNAE existente ou cria novo caso não encontrado */
   /* private Cnae obterOuCriarCnae(GravarBanco banco, SolicitacaoLicencaDto solicitacao, String cdCnae) {
        Cnae cnae = banco.consultarCnaePorId(cdCnae);
        if (cnae == null) {
            for (CnaeDto dto : solicitacao.getEstabelecimento().getCnaes()) {
                if (dto.getCodigo() == Integer.parseInt(cdCnae)) {
                    cnae = new Cnae();
                    cnae.setCdCnae(dto.getCodigo().toString());
                    cnae.setDsDescricao(dto.getDescricao().toUpperCase());
                    banco.salva(cnae);
                    break;
                }
            }
        }
        return cnae != null ? cnae : banco.consultarCnaePorId(cdCnae);
    }*/

	
}