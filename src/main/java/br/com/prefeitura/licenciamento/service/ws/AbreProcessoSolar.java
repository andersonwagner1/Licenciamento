package br.com.prefeitura.licenciamento.service.ws;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.cfg.CoercionInputShape;
import com.fasterxml.jackson.databind.type.LogicalType;

import br.com.prefeitura.licenciamento.api.ApiCadastroInteressado;
import br.com.prefeitura.licenciamento.api.ApiCadastroProcesso;
import br.com.prefeitura.licenciamento.dto.SolicitacaoLicencaDTO;
import br.com.prefeitura.licenciamento.main.ETipoAcao;
import br.com.prefeitura.licenciamento.model.Cnae;
import br.com.prefeitura.licenciamento.model.JucespCnaeProcesso;
import br.com.prefeitura.licenciamento.model.ProtocoloLicenciamento;
import br.com.prefeitura.licenciamento.repository.CnaeRepository;
import br.com.prefeitura.licenciamento.repository.EmpresaLicenciamentoRepository;
import br.com.prefeitura.licenciamento.repository.ProtocoloJucespCnaeRepository;
import br.com.prefeitura.licenciamento.ws.InscricaoWs;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;


@Service

public class AbreProcessoSolar {

    private final boolean CADASTRAR_PROCESSO_ELETRONICO = true;
    private final Integer MESES_CORTE = 6; //mesese

    @Autowired private ProtocoloJucespCnaeRepository repositoryProtocoloJuscespCnae;
    @Autowired private CnaeRepository repositoryCnae;
    @Autowired private EmpresaLicenciamentoRepository repositoriaLicenciamento;

    public void iniciarProcedimento() throws IOException, InterruptedException {
       
        cadastrarProcesso();
       
    }


    private boolean cadastrarProcesso() throws IOException, InterruptedException {
       // GravarBanco banco = new GravarBanco();
        ApiCadastroProcesso api = new ApiCadastroProcesso();
        InscricaoWs ws = new InscricaoWs();
        ObjectMapper mapper = new ObjectMapper();
         // 1. Configuração de Coerção (A solução para o erro atual)
        // Isso diz: "Sempre que encontrar uma String VAZIA para qualquer tipo de POJO, transforme em NULL"
        mapper.coercionConfigFor(LogicalType.POJO)
              .setCoercion(CoercionInputShape.EmptyString, CoercionAction.AsNull);
        
        // 2. Aceita objeto único onde deveria ser lista (Redesim style)
        mapper.enable(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        
        // 3. Ignora campos que você não mapeou
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        
        // 4. Suporte para as datas do Java 8+
        mapper.registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());


        List<JucespCnaeProcesso> cnaesAgurdandoParaGerar = repositoryProtocoloJuscespCnae.listarCnaesAguardandoParaCarregar();        
        for (JucespCnaeProcesso processoCnae : cnaesAgurdandoParaGerar) {
            //repositoryProtocoloJuscespCnae.findById(processoCnae.getId().getIdSolicitacao())
            ProtocoloLicenciamento protocolo = repositoriaLicenciamento.buscarPorIdDaChave(processoCnae.getId().getIdSolicitacao());
            //System.out.println(protocolo.getJson());
            SolicitacaoLicencaDTO solicitacao = mapper.readValue(protocolo.getJson(), SolicitacaoLicencaDTO.class);

            String[] dadosExtras = ws.consultaEmpresaAbacoPorCnpj(solicitacao.getCNPJ());
            Cnae cnae = obterOuCriarCnae(solicitacao, processoCnae.getId().getCdCnae());
            
            //Realizar a pesquisa se exoste processo eletronioco cadastrado com registro anteriores ao atual
            List<JucespCnaeProcesso> historico = repositoryProtocoloJuscespCnae.buscarCnaesAnteriores(processoCnae.getId().getCdCnae(), solicitacao.getCNPJ(), protocolo.getId().toString());
            //List<JucespCnaeProcesso> historico = banco.verificarSeHouveRegistroCnaeSolicitado(processoCnae.getId().getCdCnae(), solicitacao.getCNPJ(), protocolo.getId());
            ETipoAcao acao = historico.isEmpty() ? ETipoAcao.INCLUSAO : ETipoAcao.RENOVACAO;
            protocolo.setIcAcao(acao);
            processoCnae.setIcTipoAcao(acao);
            
            
            LocalDate hojeMenosSeisMeses = LocalDate.now().minusMonths(MESES_CORTE);

            // 2. Converte LocalDate para java.util.Date (que o JPA exige para o parâmetro Date)
            Date dataCorte = Date.from(hojeMenosSeisMeses.atStartOfDay(ZoneId.systemDefault()).toInstant());
            ///Verifica se existe utplicada em menos de dois anos
            //verifica se não existe outro protocolo cnae aberto
            List<JucespCnaeProcesso> existeProtocoloJaAberto = repositoryProtocoloJuscespCnae.verificarDuplicidade(processoCnae.getId().getCdCnae(), solicitacao.getCNPJ(), protocolo.getId().toString(), dataCorte);
            //List<JucespCnaeProcesso> existeProtocoloJaAberto = banco.verificarSeHouveAlgumaOutraSolicitacaoComMesmoCnae(processoCnae.getId().getCdCnae(), solicitacao.getCNPJ(), protocolo.getId());
            System.out.println();
            System.out.println("ESTOU AQUI 0" + existeProtocoloJaAberto.size());
            if(existeProtocoloJaAberto.size() > 0){
            	processoCnae.setIcTipoAcao(ETipoAcao.DUPLICADO);
            	processoCnae.setDsNumeroProcesso(existeProtocoloJaAberto.get(0).getDsNumeroProcesso() == null ? protocolo.getNrProtocolo() : existeProtocoloJaAberto.get(0).getId().getIdSolicitacao() + " - " + existeProtocoloJaAberto.get(0).getDsNumeroProcesso());
            	repositoriaLicenciamento.save(protocolo); //lembrando que o processoCnae esta na memoria;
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
            repositoryProtocoloJuscespCnae.save(processoCnae);
        }
        return false;
    }


     private void cadastrarInteressados(String json) throws IOException, InterruptedException {
        ApiCadastroInteressado api = new ApiCadastroInteressado();
        InscricaoWs ws = new InscricaoWs();
        ObjectMapper mapper = new ObjectMapper();
         // 1. Configuração de Coerção (A solução para o erro atual)
        // Isso diz: "Sempre que encontrar uma String VAZIA para qualquer tipo de POJO, transforme em NULL"
        mapper.coercionConfigFor(LogicalType.POJO)
              .setCoercion(CoercionInputShape.EmptyString, CoercionAction.AsNull);
        
        // 2. Aceita objeto único onde deveria ser lista (Redesim style)
        mapper.enable(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        
        // 3. Ignora campos que você não mapeou
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        
        // 4. Suporte para as datas do Java 8+
        mapper.registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());

     
        

        SolicitacaoLicencaDTO solicitacao = mapper.readValue(json, SolicitacaoLicencaDTO.class);
        String[] dadosExtras = ws.consultaEmpresaAbacoPorCnpj(solicitacao.getCNPJ());

        api.cadastrarInteressado(solicitacao, dadosExtras);
    }


      /** Monta o endereço completo da viabilidade */
     private String montarEnderecoViabilidade(SolicitacaoLicencaDTO solicitacao) {
        return solicitacao.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().get(0).getTipoLogradouro().getDescricao() + " " +
               solicitacao.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().get(0).getLogradouro() + ", " +
               solicitacao.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().get(0).getNumero() + " - " +
               solicitacao.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().get(0).getBairro() + " " +
               solicitacao.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().get(0).getMunicipio().getDescricao();
    }


    /** Obtém CNAE existente ou cria novo caso não encontrado 
    private Cnae obterOuCriarCnae1(SolicitacaoLicencaDTO solicitacao, String cdCnae) {
         Optional<Cnae> optcnae = repositoryCnae.findById(cdCnae);
        if (optcnae.isEmpty()) {
            for (br.com.prefeitura.licenciamento.dto.Cnae dto : solicitacao.getEstabelecimento().getCnaes().getCnae()) {
                if (dto.getCodigo().equals(cdCnae)) {
                    Cnae cnae = new Cnae();
                    cnae.setCdCnae(dto.getCodigo().toString());
                    cnae.setDsDescricao(dto.getDescricao().toUpperCase());
                    repositoryCnae.save(cnae);
                    break;
                }
            }
        }
        return optcnae.isEmpty() ? repositoryCnae.findById(cdCnae).get() : optcnae.get();
    }

*/
   private Cnae obterOuCriarCnae(SolicitacaoLicencaDTO solicitacao, String cdCnae) {
    // 1. Tenta buscar no banco primeiro
        Optional<Cnae> cnaeExistente = repositoryCnae.findById(cdCnae);
        if (cnaeExistente.isPresent()) {
            return cnaeExistente.get();
        }

    // 2. Se não achou, percorre a lista do DTO para criar
        for (br.com.prefeitura.licenciamento.dto.Cnae dto : solicitacao.getEstabelecimento().getCnaes().getCnae()) {
        
            if (dto.getCodigo().equals(cdCnae)) {
                Cnae novoCnae = new Cnae();
                novoCnae.setCdCnae(dto.getCodigo());
                novoCnae.setDsDescricao(dto.getDescricao().toUpperCase());
                
                // 3. Salva e já retorna o objeto que o save devolve
                return repositoryCnae.save(novoCnae);
            }
        }

    // 4. Se chegou aqui, não achou no banco nem no DTO
        return null; 
    }




}

