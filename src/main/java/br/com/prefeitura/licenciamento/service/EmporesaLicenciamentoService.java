package br.com.prefeitura.licenciamento.service;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.prefeitura.licenciamento.api.ApiCadastroInteressado;
import br.com.prefeitura.licenciamento.api.ApiCadastroProcesso;
import br.com.prefeitura.licenciamento.config.ObjectMapperConfig;
import br.com.prefeitura.licenciamento.dao.CnaeDao;
import br.com.prefeitura.licenciamento.dto.Cnae;
import br.com.prefeitura.licenciamento.dto.DtoFiltro;
import br.com.prefeitura.licenciamento.dto.DtoLicenciamento;
import br.com.prefeitura.licenciamento.dto.DtoProcessoCnae;
import br.com.prefeitura.licenciamento.dto.LicencaEntity;

import br.com.prefeitura.licenciamento.dto.SolicitacaoLicencaDTO;

import br.com.prefeitura.licenciamento.exception.ProcessoNaoEncontradoException;
import br.com.prefeitura.licenciamento.main.ESituacao;
import br.com.prefeitura.licenciamento.main.ETipoAcao;

import br.com.prefeitura.licenciamento.model.JucespCnaeProcesso;
import br.com.prefeitura.licenciamento.model.ProtocoloLicenciamento;
import br.com.prefeitura.licenciamento.repository.CnaeRepository;
import br.com.prefeitura.licenciamento.repository.EmpresaLicenciamentoRepository;
import br.com.prefeitura.licenciamento.repository.ProtocoloJucespCnaeRepository;
import br.com.prefeitura.licenciamento.ws.InscricaoWs;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.cfg.CoercionInputShape;
import com.fasterxml.jackson.databind.type.LogicalType;


@Service 
public class EmporesaLicenciamentoService {
	
	private EmpresaLicenciamentoRepository empresaLicenciamentoRepository;
	
	private ProtocoloJucespCnaeRepository protocoloJucespCnaeRepository;

	private CnaeRepository cnaeRespoCnaeRepository;

	private CnaeDao cnaeDao;
	
	

	@Autowired
	public EmporesaLicenciamentoService(			
			CnaeDao cnaeDao,
			EmpresaLicenciamentoRepository repository, 
			CnaeRepository cnaeRespoCnaeRepository,
			ProtocoloJucespCnaeRepository protocoloJucespCnaeRepository){
		this.empresaLicenciamentoRepository= repository;
		this.cnaeRespoCnaeRepository  = cnaeRespoCnaeRepository;
		this.protocoloJucespCnaeRepository = protocoloJucespCnaeRepository;
		
		
	}
	
	public List<String[]> contagemLicencasPorSituaacao() throws SQLException{
		return cnaeDao.contagemLicencasPorSituacao();
	}
 	
	public String enviarProtocolo(Integer idLicenca) throws ProcessoNaoEncontradoException, JsonParseException, JsonMappingException, IOException, InterruptedException {
		List<JucespCnaeProcesso> listarCnaes = protocoloJucespCnaeRepository.listarCnaesAltoRiscoParaRealizarCarga(idLicenca.toString());
		System.out.println("verificado a quantidade cnales");
		
        ApiCadastroProcesso api = new ApiCadastroProcesso();
        InscricaoWs ws = new InscricaoWs();
        ObjectMapper mapper = new ObjectMapperConfig();
         // 1. Configuração de Coerção (A solução para o erro atual)
        // Isso diz: "Sempre que encontrar uma String VAZIA para qualquer tipo de POJO, transforme em NULL"
       // mapper.coercionConfigFor(LogicalType.POJO)
        //      .setCoercion(CoercionInputShape.EmptyString, CoercionAction.AsNull);
        
        // 2. Aceita objeto único onde deveria ser lista (Redesim style)
       // mapper.enable(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        
        // 3. Ignora campos que você não mapeou
        //mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        
        // 4. Suporte para as datas do Java 8+
       // mapper.registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());
		

		//System.out.println("pesquisa de protocolos");
       
        ProtocoloLicenciamento protocolo = empresaLicenciamentoRepository.findById(idLicenca).get();
        for (JucespCnaeProcesso processo : listarCnaes) {
            
            SolicitacaoLicencaDTO solicitacao = mapper.readValue(protocolo.getJson(), SolicitacaoLicencaDTO.class);
			System.out.println("aqui 1");

            String[] dadosExtras = ws.consultaEmpresaAbacoPorCnpj(solicitacao.getCNPJ());
			//if(dadosExtras[0].isEmpty() && dadosExtras[1].isEmpty()){
			//	throw new ProcessoNaoEncontradoException("Empresa não foi cadastrado no sistema VRE");
			//}
			//System.out.println("aqui 2");

            br.com.prefeitura.licenciamento.model.Cnae cnae = cnaeRespoCnaeRepository.findById(processo.getId().getCdCnae()).get();
//System.out.println("aqui 3");
            String[] numeroProcesso = api.cadastrarProcessoVigilancia(
            		processo.getIcTipoAcao() == ETipoAcao.LICENCIADO,
                    solicitacao.getProtocoloViabilidade(),
                    montarEnderecoViabilidade(solicitacao),
                    solicitacao.getCNPJ(),
                    dadosExtras[2],
                    cnae.getCdCnae(),
                    cnae.getDsDescricao(),
                    solicitacao.getSolicitante().getTelefone().toString(),
                    solicitacao.getSolicitante().getEmail()
                    );
//System.out.println("aqui 4");
            if ("CADASTRAR".equals(numeroProcesso[0])) {
                boolean sucesso = cadastrarInteressados(protocolo.getJson(), protocolo);
				if(!sucesso){
					return "falha ao cadastrar interessado";
				}
                numeroProcesso = api.cadastrarProcessoVigilancia(
                		processo.getIcTipoAcao() == ETipoAcao.LICENCIADO,
                        solicitacao.getProtocoloViabilidade(),
                        montarEnderecoViabilidade(solicitacao),
                        solicitacao.getCNPJ(),
                        dadosExtras[2],
                        cnae.getCdCnae(),
                        cnae.getDsDescricao(),
                        solicitacao.getSolicitante().getTelefone().toString(),
                        solicitacao.getSolicitante().getEmail()
                		
                		);
            }
//System.out.println("aqui 5");
            processo.setDsNumeroProcesso(numeroProcesso[0]);             
            protocoloJucespCnaeRepository.save(processo);
           
           
        }
        //System.out.println("aqui 6");
        protocolo.setIcSituacao(ESituacao.CONCLUIDO);
        empresaLicenciamentoRepository.save(protocolo);
        return "Sucesso";
        		
	}
	
	 /** Cadastra interessados com base em JSON */
   /* private boolean cadastrarInteressados(String json) throws IOException, InterruptedException {
        ApiCadastroInteressado api = new ApiCadastroInteressado();
        InscricaoWs ws = new InscricaoWs();
        ObjectMapper mapper = new ObjectMapperConfig();

        SolicitacaoLicencaDTO solicitacao = mapper.readValue(json, SolicitacaoLicencaDTO.class);
        String[] dadosExtras = ws.consultaEmpresaAbacoPorCnpj(solicitacao.getCNPJ());

        return api.cadastrarInteressado(solicitacao, dadosExtras);
    }*/

	private boolean cadastrarInteressados(String json, ProtocoloLicenciamento protocolo) throws IOException, InterruptedException {
        ApiCadastroInteressado api = new ApiCadastroInteressado();
		InscricaoWs ws = new InscricaoWs();
        ObjectMapper mapper = new ObjectMapperConfig();

        SolicitacaoLicencaDTO solicitacao = mapper.readValue(json, SolicitacaoLicencaDTO.class);
        
        //Realizado o cadastro
        String[] dadosExtras = ws.consultaEmpresaAbacoPorCnpj(solicitacao.getCNPJ());
        if(dadosExtras[0].isEmpty() && dadosExtras[1].isEmpty()) {
        	dadosExtras[0] = protocolo.getDsRazaoSocial();
        }

        return api.cadastrarInteressado(solicitacao, dadosExtras);
    }

	
	  private String montarEnderecoViabilidade(SolicitacaoLicencaDTO solicitacao) {
	        return solicitacao.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().get(0).getTipoLogradouro().getDescricao() + " " +
	               solicitacao.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().get(0).getLogradouro() + ", " +
	               solicitacao.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().get(0).getNumero() + " - " +
	               solicitacao.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().get(0).getBairro() + " " +
	               solicitacao.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().get(0).getMunicipio().getDescricao();
	    }
	  
	  
	  public List<DtoLicenciamento> listarTodosProtocolosRelatorioAlex(DtoFiltro filtro) {
		    List<DtoLicenciamento> licenciamentos = new ArrayList<>();

		    // Consulta por CNPJ
		    if (filtro.getNrCnpj() != null && !filtro.getNrCnpj().isEmpty()) {
		        List<ProtocoloLicenciamento> listaCnpj = empresaLicenciamentoRepository.consultaProcessoPorCnpj(filtro.getNrCnpj());
		        for (ProtocoloLicenciamento p : listaCnpj) {
		        	if(p.getNrProtocolo() != null){
		        		licenciamentos.add(preenhecCampos(p));
		        	}
		        }
		        return licenciamentos;
		    }

		    // Consulta por Protocolo
		    if (filtro.getNrProtocolo() != null && !filtro.getNrProtocolo().isEmpty()) {
		        List<ProtocoloLicenciamento> listaProtocolo = empresaLicenciamentoRepository.consultaProcessoPorProtocolo(filtro.getNrProtocolo());
		        for (ProtocoloLicenciamento p : listaProtocolo) {
		            licenciamentos.add(preenhecCampos(p));
		        }
		        return licenciamentos;
		    }

		    List<ProtocoloLicenciamento> listaData = null;
		    if(filtro.getIcSituacao() == null || filtro.getIcSituacao() == null){
		    	listaData = empresaLicenciamentoRepository.listarProtocolos(filtro.getDtInicial(), filtro.getDtFinal());
		    }else{
		    	
		    	if(filtro.getIcSituacao().equals("TEM_ALTO_RISCO")){
		    		listaData = empresaLicenciamentoRepository.listarProtocolosQueTemAltoRisco(filtro.getDtInicial(), filtro.getDtFinal());	
		    	}else{
		    		listaData = empresaLicenciamentoRepository.listarProtocolos(filtro.getDtInicial(), filtro.getDtFinal(), filtro.getIcSituacao());
		    	}
		    }
		 
		    for (ProtocoloLicenciamento p : listaData) {
		        licenciamentos.add(preenhecCampos(p));
		    }

		    return licenciamentos;
		}
	  
	
	public List<DtoLicenciamento> listarTodosProtocolos(DtoFiltro filtro) {
	    List<DtoLicenciamento> licenciamentos = new ArrayList<>();

	    // Consulta por CNPJ
	    if (filtro.getNrCnpj() != null && !filtro.getNrCnpj().isEmpty()) {
	        List<ProtocoloLicenciamento> listaCnpj = empresaLicenciamentoRepository.consultaProcessoPorCnpj(filtro.getNrCnpj());
	        for (ProtocoloLicenciamento p : listaCnpj) {
	            licenciamentos.add(preenhecCampos(p));
	        }
	        return licenciamentos;
	    }

	    // Consulta por Protocolo
	    if (filtro.getNrProtocolo() != null && !filtro.getNrProtocolo().isEmpty()) {
	        List<ProtocoloLicenciamento> listaProtocolo = empresaLicenciamentoRepository.consultaProcessoPorProtocolo(filtro.getNrProtocolo());
	        for (ProtocoloLicenciamento p : listaProtocolo) {
	            licenciamentos.add(preenhecCampos(p));
	        }
	        return licenciamentos;
	    }

	    List<ProtocoloLicenciamento> listaData = null;
	    if(filtro.getIcSituacao() == null || filtro.getIcSituacao()==  null){
	    	listaData = empresaLicenciamentoRepository.listarProtocolos(filtro.getDtInicial(), filtro.getDtFinal());
	    }else{
	    	
	    	if(filtro.getIcSituacao().equals("TEM_ALTO_RISCO")){
	    		listaData = empresaLicenciamentoRepository.listarProtocolosQueTemAltoRisco(filtro.getDtInicial(), filtro.getDtFinal());	
	    	}else{
	    		listaData = empresaLicenciamentoRepository.listarProtocolos(filtro.getDtInicial(), filtro.getDtFinal(), filtro.getIcSituacao());
	    	}
	    }
	 
	    for (ProtocoloLicenciamento p : listaData) {
	        licenciamentos.add(preenhecCampos(p));
	    }

	    return licenciamentos;
	}
  	
  	
  	private DtoLicenciamento preenhecCampos(ProtocoloLicenciamento p) {
  		//System.out.println(p.getNrProtocolo());
  		DtoLicenciamento dto = new DtoLicenciamento();
			dto.setNumeroProtocolo(p.getNrProtocolo());
			dto.setRazaoSocial(p.getDsRazaoSocial());
			dto.setDto(converterParaDto(p.getJson()));
			dto.setIdSolicitacaoLicenca(p.getId().longValue());
			dto.setIcSituacao(p.getIcSituacao().toString());
			
			//JucespCnaeProcessoId pt = new JucespCnaeProcessoId();
  			
  			List<DtoProcessoCnae> lsitaCnesAltoRisco = new ArrayList<DtoProcessoCnae>();
  			for(JucespCnaeProcesso t : protocoloJucespCnaeRepository.listarCnaesAltoRiscoMostraTabela(dto.getIdSolicitacaoLicenca().toString())){
  				DtoProcessoCnae altoRisco = new DtoProcessoCnae();
  				altoRisco.setCdCnae(t.getId().getCdCnae());
  				altoRisco.setIcAcao(t.getIcTipoAcao());				
				Optional<br.com.prefeitura.licenciamento.model.Cnae> ts = cnaeRespoCnaeRepository.findById(t.getId().getCdCnae());				
				if(ts.isPresent()){
					altoRisco.setDsCnae(ts.get().getDsDescricao());
				}else{
					altoRisco.setDsCnae("CNAE NÃO REGISTRADO NA TABELA DE JUCESP_CNAE - " + t.getId().getCdCnae());
				}
  				//Cnae cnae = cnaeRespoCnaeRepository.findById(t.getId().getCdCnae()).get();
  				//if(cnae == null){
  					
  				//}else{
  					
  				//}
  				
  				altoRisco.setNumeroProcesso(t.getDsNumeroProcesso());
  				lsitaCnesAltoRisco.add(altoRisco);
  			}
  			
  		
  			dto.setListaCnaes(lsitaCnesAltoRisco);
			
			List<LicencaEntity> licencaoOrgaoSelecionado = filtreApenasOrgaoSeleicionado(dto, 4);
			dto.setVigilancia(licencaoOrgaoSelecionado);
			
			encontrarRisco(licencaoOrgaoSelecionado, dto.getDto().getEstabelecimento().getCnaes().getCnae());
			
			List<LicencaEntity> licencaoOrgaoSelecionadoMeioAmbiente = filtreApenasOrgaoSeleicionado(dto, 6);
			dto.setMeioAmbiente(licencaoOrgaoSelecionadoMeioAmbiente);
			return dto;
	}


	/**
  	 * Adiciona o risco
  	 * @param licencaoOrgaoSelecionado
  	 * @param list
  	 */
  	private void encontrarRisco(List<LicencaEntity> licencaoOrgaoSelecionado, List<Cnae> list) {
  		if (licencaoOrgaoSelecionado == null || list == null) {
  			return;
  		}
  		for(LicencaEntity dto :  licencaoOrgaoSelecionado){
  			String codigoCnae = dto.getDetalhe().replace(".","").replace("/", "").replace("-", "");
  			for(Cnae cnae :  list){
  				if(codigoCnae.equals(cnae.getCodigo().toString())){
  					cnae.setRisco(dto.getRisco().getDescricao());
  				}
  			}
  		}
	}

private List<LicencaEntity> filtreApenasOrgaoSeleicionado(DtoLicenciamento dtos, Integer codigoOrgao) {
    List<LicencaEntity> licen = new ArrayList<>();
    
    // Ordem corrigida: do pai para o filho para evitar NullPointerException
    if (dtos == null || dtos.getDto() == null || dtos.getDto().getLicencas() == null) {
        return licen; // Retorna lista vazia em vez de null para evitar erros nos loops seguintes
    }

    for (LicencaEntity dto : dtos.getDto().getLicencas().getLicencaEntity()) {
        if (dto.getOrgaoLicenca() != null && dto.getOrgaoLicenca().getCodigo().equals(codigoOrgao)) {
            licen.add(dto);
        }
    }
    return licen;
}
  	
  	
  	
	private SolicitacaoLicencaDTO converterParaDto(String json){
  		ObjectMapper mapper = new ObjectMapperConfig();
        try {
           // SolicitacaoLicencaDTO dto = mapper.readValue(json, SolicitacaoLicencaDTO.class);
            //return dto;

			
        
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

        return mapper.readValue(json, SolicitacaoLicencaDTO.class);




        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
  	}
	
	/*public List<String[]> contagem(){
		//contagemLicencasPorSituaacao
	}*/

	/**
	 * Metodo para buscar no banco de dados os dados detalhado da JUCESP
	 * @param idSolicitacaoLicenca
	 * @return
	 * @throws ProcessoNaoEncontradoException
	 */
	public DtoLicenciamento consultarProtocolo(Integer idSolicitacaoLicenca) throws ProcessoNaoEncontradoException {
		
		ProtocoloLicenciamento empresa = empresaLicenciamentoRepository.findById(idSolicitacaoLicenca).get();
		
		if(empresa == null){
			throw new ProcessoNaoEncontradoException("Processo não encontrado ou não existe");
		}
		
		DtoLicenciamento dt= new DtoLicenciamento();
		dt.setNumeroProtocolo(empresa.getNrProtocolo());
		dt.setDto(converterParaDto(empresa.getJson()));
		
		List<LicencaEntity> licencaVigilancai = new ArrayList<LicencaEntity>();
		List<LicencaEntity> licencaMeioAmbiente = new ArrayList<LicencaEntity>();
		
		//CODIGO 6 MEIO AMBIENTE
		//CODIGO 4 VIGILANCAI SANITARIA
		
		//separar vigilanca com o meio mabinet
		if(dt.getDto() == null || dt.getDto().getLicencas()==null){
			return dt;
		}
		for(LicencaEntity licenca : dt.getDto().getLicencas().getLicencaEntity()){
			if(licenca.getOrgaoLicenca().getCodigo().equals("4")){
				licencaVigilancai.add(licenca);
				
			}
			
			if(licenca.getOrgaoLicenca().getCodigo().equals("6")){
				licencaMeioAmbiente.add(licenca);
			}
						
		}
		
		encontrarRisco(licencaVigilancai, dt.getDto().getEstabelecimento().getCnaes().getCnae());
		dt.setVigilancia(licencaVigilancai);
		dt.setMeioAmbiente(licencaMeioAmbiente);
		return dt;
	}
}