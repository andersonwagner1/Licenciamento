package br.com.prefeitura.licenciamento.service;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.prefeitura.licenciamento.api.ApiCadastroInteressado;
import br.com.prefeitura.licenciamento.api.ApiCadastroProcesso;
import br.com.prefeitura.licenciamento.dao.CnaeDao;
import br.com.prefeitura.licenciamento.dto.CnaeDto;
import br.com.prefeitura.licenciamento.dto.DtoFiltro;
import br.com.prefeitura.licenciamento.dto.DtoLicenciamento;
import br.com.prefeitura.licenciamento.dto.DtoProcessoCnae;
import br.com.prefeitura.licenciamento.dto.LicencaDto;
import br.com.prefeitura.licenciamento.dto.SolicitacaoLicencaDto;
import br.com.prefeitura.licenciamento.exception.ProcessoNaoEncontradoException;
import br.com.prefeitura.licenciamento.main.ETipoAcao;
import br.com.prefeitura.licenciamento.model.Cnae;
import br.com.prefeitura.licenciamento.model.JucespCnaeProcesso;
import br.com.prefeitura.licenciamento.model.ProtocoloLicenciamento;
import br.com.prefeitura.licenciamento.repository.CnaeRepository;
import br.com.prefeitura.licenciamento.repository.EmpresaLicenciamentoRepository;
import br.com.prefeitura.licenciamento.repository.ProtocoloJucespCnaeRepository;
import br.com.prefeitura.licenciamento.ws.InscricaoWs;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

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
		
		
        ApiCadastroProcesso api = new ApiCadastroProcesso();
        InscricaoWs ws = new InscricaoWs();
        ObjectMapper mapper = new ObjectMapper();

       
        ProtocoloLicenciamento protocolo = empresaLicenciamentoRepository.findById(idLicenca).get();
        for (JucespCnaeProcesso processo : listarCnaes) {
            
            SolicitacaoLicencaDto solicitacao = mapper.readValue(protocolo.getJson(), SolicitacaoLicencaDto.class);

            String[] dadosExtras = ws.consultaEmpresaAbacoPorCnpj(solicitacao.getCnpj());
			if(dadosExtras[0].isEmpty() && dadosExtras[1].isEmpty()){
				throw new ProcessoNaoEncontradoException("Empresa não foi cadastrado no sistema VRE");
			}
			
            Cnae cnae = cnaeRespoCnaeRepository.findById(processo.getId().getCdCnae()).get();

            String[] numeroProcesso = api.cadastrarProcessoVigilancia(
            		processo.getIcTipoAcao() == ETipoAcao.LICENCIADO,
                    solicitacao.getProtocoloViabilidade(),
                    montarEnderecoViabilidade(solicitacao),
                    solicitacao.getCnpj(),
                    dadosExtras[2],
                    cnae.getCdCnae(),
                    cnae.getDsDescricao(),
                    solicitacao.getSolicitante().getTelefone().toString(),
                    solicitacao.getSolicitante().getEmail()
                    );

            if ("CADASTRAR".equals(numeroProcesso[0])) {
                boolean sucesso = cadastrarInteressados(protocolo.getJson());
				if(!sucesso){
					return "falha ao cadastrar interessado";
				}
                numeroProcesso = api.cadastrarProcessoVigilancia(
                		processo.getIcTipoAcao() == ETipoAcao.LICENCIADO,
                        solicitacao.getProtocoloViabilidade(),
                        montarEnderecoViabilidade(solicitacao),
                        solicitacao.getCnpj(),
                        dadosExtras[2],
                        cnae.getCdCnae(),
                        cnae.getDsDescricao(),
                        solicitacao.getSolicitante().getTelefone().toString(),
                        solicitacao.getSolicitante().getEmail()
                		
                		);
            }

            processo.setDsNumeroProcesso(numeroProcesso[0]);             
            protocoloJucespCnaeRepository.save(processo);
           
           
        }
        
        protocolo.setIcSituacao("CONCLUIDO");
        empresaLicenciamentoRepository.save(protocolo);
        return "Sucesso";
        		
	}
	
	 /** Cadastra interessados com base em JSON */
    private boolean cadastrarInteressados(String json) throws IOException, InterruptedException {
        ApiCadastroInteressado api = new ApiCadastroInteressado();
        InscricaoWs ws = new InscricaoWs();
        ObjectMapper mapper = new ObjectMapper();

        SolicitacaoLicencaDto solicitacao = mapper.readValue(json, SolicitacaoLicencaDto.class);
        String[] dadosExtras = ws.consultaEmpresaAbacoPorCnpj(solicitacao.getCnpj());

        return api.cadastrarInteressado(solicitacao, dadosExtras);
    }
	
	  private String montarEnderecoViabilidade(SolicitacaoLicencaDto solicitacao) {
	        return solicitacao.getEstabelecimento().getEnderecosViabilidade().get(0).getTipoLogradouro().getDescricao() + " " +
	               solicitacao.getEstabelecimento().getEnderecosViabilidade().get(0).getLogradouro() + ", " +
	               solicitacao.getEstabelecimento().getEnderecosViabilidade().get(0).getNumero() + " - " +
	               solicitacao.getEstabelecimento().getEnderecosViabilidade().get(0).getBairro() + " " +
	               solicitacao.getEstabelecimento().getEnderecosViabilidade().get(0).getMunicipio().getDescricao();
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
		    if(filtro.getIcSituacao() == null || filtro.getIcSituacao().isEmpty()){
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
	    if(filtro.getIcSituacao() == null || filtro.getIcSituacao().isEmpty()){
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
			dto.setIcSituacao(p.getIcSituacao());
			
			//JucespCnaeProcessoId pt = new JucespCnaeProcessoId();
  			
  			List<DtoProcessoCnae> lsitaCnesAltoRisco = new ArrayList<DtoProcessoCnae>();
  			for(JucespCnaeProcesso t : protocoloJucespCnaeRepository.listarCnaesAltoRiscoMostraTabela(dto.getIdSolicitacaoLicenca().toString())){
  				DtoProcessoCnae altoRisco = new DtoProcessoCnae();
  				altoRisco.setCdCnae(t.getId().getCdCnae());
  				altoRisco.setIcAcao(t.getIcTipoAcao());				
				Optional<Cnae> ts = cnaeRespoCnaeRepository.findById(t.getId().getCdCnae());				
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
			
			List<LicencaDto> licencaoOrgaoSelecionado = filtreApenasOrgaoSeleicionado(dto, 4);
			dto.setVigilancia(licencaoOrgaoSelecionado);
			
			encontrarRisco(licencaoOrgaoSelecionado, dto.getDto().getEstabelecimento().getCnaes());
			
			List<LicencaDto> licencaoOrgaoSelecionadoMeioAmbiente = filtreApenasOrgaoSeleicionado(dto, 6);
			dto.setMeioAmbiente(licencaoOrgaoSelecionadoMeioAmbiente);
			return dto;
	}


	/**
  	 * Adiciona o risco
  	 * @param licencaoOrgaoSelecionado
  	 * @param list
  	 */
  	private void encontrarRisco(List<LicencaDto> licencaoOrgaoSelecionado, List<CnaeDto> list) {
  		if(licencaoOrgaoSelecionado == null){
  			return;
  		}
  		for(LicencaDto dto :  licencaoOrgaoSelecionado){
  			String codigoCnae = dto.getDetalhe().replace(".","").replace("/", "").replace("-", "");
  			for(CnaeDto cnaeDto :  list){
  				if(codigoCnae.equals(cnaeDto.getCodigo().toString())){
  					cnaeDto.setRisco(dto.getRisco().getDescricao());
  				}
  			}
  		}
	}

	private List<LicencaDto> filtreApenasOrgaoSeleicionado(DtoLicenciamento dtos, Integer codigoOrgao){
  		List<LicencaDto> licen = new ArrayList<LicencaDto>();
  		if(dtos.getDto().getLicencas() == null || dtos.getDto() == null || dtos == null){
  			return null;
  		}
  		for(LicencaDto dto :  dtos.getDto().getLicencas()){
  			if(dto.getOrgaoLicenca().getCodigo() == codigoOrgao){
  				licen.add(dto);
  			}
  		}
  		
  		return licen;
  	}
  	
  	
  	
	private SolicitacaoLicencaDto converterParaDto(String json){
  		ObjectMapper mapper = new ObjectMapper();
        try {
            SolicitacaoLicencaDto dto = mapper.readValue(json, SolicitacaoLicencaDto.class);
            return dto;

        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
  	}
	
	/*public List<String[]> contagem(){
		//contagemLicencasPorSituaacao
	}*/

	public DtoLicenciamento consultarProtocolo(Integer idSolicitacaoLicenca) throws ProcessoNaoEncontradoException {
		
		ProtocoloLicenciamento empresa = empresaLicenciamentoRepository.findById(idSolicitacaoLicenca).get();
		
		if(empresa == null){
			throw new ProcessoNaoEncontradoException("Processo não encontrado ou não existe");
		}
		
		DtoLicenciamento dt= new DtoLicenciamento();
		dt.setNumeroProtocolo(empresa.getNrProtocolo());
		dt.setDto(converterJsonParaDto(empresa.getJson()));
		
		List<LicencaDto> licencaVigilancai = new ArrayList<LicencaDto>();
		List<LicencaDto> licencaMeioAmbiente = new ArrayList<LicencaDto>();
		
		//CODIGO 6 MEIO AMBIENTE
		//CODIGO 4 VIGILANCAI SANITARIA
		
		//separar vigilanca com o meio mabinet
		if(dt.getDto() == null || dt.getDto().getLicencas()==null){
			return dt;
		}
		for(LicencaDto licenca : dt.getDto().getLicencas()){
			if(licenca.getOrgaoLicenca().getCodigo() == 4){
				licencaVigilancai.add(licenca);
				
			}
			
			if(licenca.getOrgaoLicenca().getCodigo() == 6){
				licencaMeioAmbiente.add(licenca);
			}
						
		}
		
		encontrarRisco(licencaVigilancai, dt.getDto().getEstabelecimento().getCnaes());
		dt.setVigilancia(licencaVigilancai);
		dt.setMeioAmbiente(licencaMeioAmbiente);
		return dt;
	}
	
	private SolicitacaoLicencaDto converterJsonParaDto(String empresa) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.readValue(empresa, SolicitacaoLicencaDto.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null; // ou lançar uma exceção customizada
        }
    }




}