package br.com.prefeitura.licenciamento.controller;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.prefeitura.licenciamento.dto.Cnae;
import br.com.prefeitura.licenciamento.dto.DadosImovel;
import br.com.prefeitura.licenciamento.dto.DtoFiltro;
import br.com.prefeitura.licenciamento.dto.DtoLicenciamento;
import br.com.prefeitura.licenciamento.dto.LicencaEntity;
import br.com.prefeitura.licenciamento.dto.RetornoDto;
import br.com.prefeitura.licenciamento.exception.ProcessoNaoEncontradoException;
import br.com.prefeitura.licenciamento.service.EmporesaLicenciamentoService;
import br.com.prefeitura.licenciamento.service.ws.AbreProcessoSolar;
import br.com.prefeitura.licenciamento.service.ws.ComunicaJucesp;
import br.com.prefeitura.licenciamento.service.ws.TrataCnaeAltoRisco;
import io.swagger.v3.oas.annotations.Operation;


import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;




@RestController
@RequestMapping("/api/licenciamento")
public class LicenciamentoController {
	 private  EmporesaLicenciamentoService processoVreService;
	 private ComunicaJucesp comunicaJucespService;
	 private TrataCnaeAltoRisco incluirCnaesAltoRisco;
	 private AbreProcessoSolar abreProcessoSolar;

	 @Autowired 
	    public LicenciamentoController(AbreProcessoSolar abreProcessoSolar, TrataCnaeAltoRisco incluirCnaesAltoRisco, ComunicaJucesp comunicaJucespService, EmporesaLicenciamentoService processoVreService) {
	        this.processoVreService = processoVreService;
			this.comunicaJucespService = comunicaJucespService;
			this.incluirCnaesAltoRisco = incluirCnaesAltoRisco;
			this.abreProcessoSolar = abreProcessoSolar;
	    }
	 

		
		@Operation(summary = "Realiza a pesquisa de licencimenamento por data inicial e final ou numero de protocolo ou cnpj da empresa, a busca é feita diretamente os registrao ja gravado na tabela", description = "Lista de registros gravado na tabela de licenciamento")
    
	 	@PostMapping("/listar") // Endpoint unificado usando o serviço
	    public ResponseEntity<RetornoDto<List<DtoLicenciamento>>> listarTodosProcesso(@RequestBody  DtoFiltro dtFiltro) {
	        List<DtoLicenciamento> resultado = processoVreService.listarTodosProtocolos(dtFiltro);
		 	RetornoDto<List<DtoLicenciamento>> re = new RetornoDto<List<DtoLicenciamento>>();
		 	re.setResultado(resultado);
		 	return new ResponseEntity<RetornoDto<List<DtoLicenciamento>>>(re, HttpStatus.OK);			
	    }

		@Operation(summary = "Realiza a carga dos licenciamentos da jucesp, por data inicial e data final", description = "Grava todos os registro que não existem na tabela de liceimento")

		@PostMapping("/carregar") // Endpoint unificado usando o serviço
	    public ResponseEntity<RetornoDto<String>> iniciarCargaDosProcesso(@RequestBody  DtoFiltro dtFiltro) throws SQLException, IOException, InterruptedException {
	         comunicaJucespService.executarManual(dtFiltro);
			 incluirCnaesAltoRisco.iniciarProcedimento();//idepmente o que ocorre sempr vai procurar o sitação aguardando
			 abreProcessoSolar.iniciarProcedimento(); // idempentet o que ocorrer sempre vai procurar processo não gerados
			 
		 	RetornoDto<String> re = new RetornoDto<String>();
		 	re.setResultado("Sucesso");
		 	return new ResponseEntity<RetornoDto<String>>(re, HttpStatus.OK);			
	    }
	 	
	 	
	 	@PostMapping("/listar-alex") // Endpoint unificado usando o serviço
	    public ResponseEntity<RetornoDto<List<Object[]>>> listarTodosProcessoAelx(@RequestBody  DtoFiltro dtFiltro) {
	 		List<DtoLicenciamento> resultado = processoVreService.listarTodosProtocolosRelatorioAlex(dtFiltro);
		 	
	 		List<Object[]> lo = new ArrayList<Object[]>();
	        for(DtoLicenciamento d : resultado){
	        	System.out.println(d.getNumeroProtocolo());
	        	
	        }
	        
	        RetornoDto<List<Object[]>> re = new RetornoDto<List<Object[]>>();
		 	re.setResultado(lo);
	        return new ResponseEntity<RetornoDto<List<Object[]>>>(re, HttpStatus.OK);			
	    }
	 	
	 	
	 	private String converterDAta(String jsonDate){
	 		if(jsonDate == null){
	 			return null;
	 		}
	        
	        // Captura apenas o número antes do sinal de fuso horário
	        Pattern pattern = Pattern.compile("/Date\\((\\d+)");
	        Matcher matcher = pattern.matcher(jsonDate);
	        
	        if (matcher.find()) {
	            long millis = Long.parseLong(matcher.group(1));
	            Date date = new Date(millis);

	            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
	            sdf.setTimeZone(TimeZone.getTimeZone("America/Sao_Paulo")); // opcional
	            String dataFormatada = sdf.format(date);

	            System.out.println(dataFormatada);
	            return dataFormatada;
	        } else {
	            System.out.println("Formato inválido de data: " + jsonDate);
	        }
	        return null;
	        
	        
	 	}
	 	
	 	
	 	@PostMapping("/relatorio-alex") // Endpoint unificado usando o serviço
	 	 public ResponseEntity<List<Object[]>> listarTodosProcessoAlex(@RequestBody  DtoFiltro dtFiltro) throws ProcessoNaoEncontradoException {
	        List<DtoLicenciamento> resultado = processoVreService.listarTodosProtocolosRelatorioAlex(dtFiltro);
	      // StringBuffer s = new StringBuffer();
	        	List<Object[]> lo = new ArrayList<Object[]>();
	        	for(DtoLicenciamento d : resultado){
	        		if(d.getNumeroProtocolo() !=null){
	        			DtoLicenciamento t = processoVreService.consultarProtocolo(d.getIdSolicitacaoLicenca().intValue());
	        			if(t.getDto().getLicencas() != null){
	        				for(LicencaEntity l : t.getDto().getLicencas().getLicencaEntity()){
	        					for(Cnae c : t.getDto().getEstabelecimento().getCnaes().getCnae()){
									//DadosImovel i = t.getDto().getEstabelecimento().getInformacoesImovel().getDadosImovel();
	        						for(DadosImovel i : d.getDto().getEstabelecimento().getInformacoesImovel().getDadosImovel()){
	        							
	        							Object[] o = new Object[16];
	        							o[0] = d.getIdSolicitacaoLicenca();
	        							o[1] = d.getRazaoSocial();	        		
	        							o[2] = " " + d.getDto().getCNPJ();
	        							o[3] = t.getNumeroProtocolo();
	        							o[4] = c.getCodigo();
	        							o[5] = c.getDescricao();
	        							o[6] = c.getPrincipal();
	        							o[7] = c.getExercidaNoLocal();
	        							o[8] = c.getSelecionadaParaLicenciamento();
	        							o[9] = c.getRisco();
	        							o[10] = l.getOrgaoLicenca().getCodigo();
	        							o[11] = l.getOrgaoLicenca().getCodigo();
	        							o[12] = converterDAta(l.getDataProtocolo());
	        							o[13] = l.getDetalhe();	        				
	        							o[14] = i.getAreaImovel();
	        							o[15] = i.getAreaEstabelecimento(); 
	        							
	        							if(l.getOrgaoLicenca().getCodigo().equals("4")){
	        								lo.add(o);
	        							}
	        						}
	        						
	        						
	        					}
	        				}
	        			}	        	
	        		}
	        	}
	        	
	        	generateCsv(lo, "arquivo.csv");
	    
	        		return new ResponseEntity<List<Object[]>>(lo, HttpStatus.OK);	
	    }
	 	
	 	
	 	/**
	     * Gera o arquivo CSV a partir de uma lista de arrays de Objetos.
	     * @param data A lista de arrays de Object contendo os dados.
	     * @param filePath O caminho e nome do arquivo CSV a ser criado.
	     */
	    public void generateCsv(List<Object[]> data, String filePath) {
	        
	        // Define o separador CSV
	        String separator = "|"; 
	        
	        // Define o cabeçalho do arquivo CSV
	        // É importante que o cabeçalho corresponda à ordem dos índices do seu array.
	        String header = "ID_SOLICITACAO|RAZAO_SOCIAL|CNPJ|PROTOCOLO|CODIGO_CNAE|DESCRICAO_CNAE|PRINCIPAL|EXERCIDA_LOCAL|SELECIONADA_LICENCA|RISCO|CODIGO_ORGAO1|CODIGO_ORGAO2|DATA_PROTOCOLO|DETALHE_LICENCA|AREA_IMOVEL|AREA_ESTABELECIMENTO";

	        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
	            
	            // 1. Escreve o cabeçalho
	            writer.println(header);

	            // 2. Processa os dados usando Streams (Java 8)
	            data.stream()
	                // Mapeia cada Object[] para uma linha de String formatada
	                .map(row -> Arrays.stream(row)
	                                  // Converte cada objeto para String, tratando nulls e caracteres especiais (se necessário)
	                                  .map(item -> escapeCsv(item, separator))
	                                  // Junta os elementos com o separador definido
	                                  .collect(Collectors.joining(separator)))
	                // Escreve cada linha no arquivo
	                .forEach(writer::println);

	            System.out.println("Arquivo CSV gerado com sucesso em: " + filePath);

	        } catch (IOException e) {
	            System.err.println("Erro ao escrever o arquivo CSV: " + e.getMessage());
	            e.printStackTrace();
	        }
	    }
	    
	    /**
	     * Helper para converter o Object em String e aplicar regras de escape CSV.
	     * Este é um escape simples: converte para String ou retorna vazio se null.
	     */
	    private static String escapeCsv(Object item, String separator) {
	        if (item == null) {
	            return ""; // Representa um valor nulo como string vazia
	        }
	        String s = item.toString();
	        
	        // Se o valor contiver o separador ou quebra de linha, é recomendável usar aspas.
	        // Este é um escape simples e pode precisar ser aprimorado para casos de produção.
	        if (s.contains(separator) || s.contains("\n") || s.contains("\"")) {
	             // Simplesmente retorna a string, mas em um cenário real deveria escapar as aspas e envolver com aspas duplas.
	             // Ex: return "\"" + s.replace("\"", "\"\"") + "\""; 
	             return s;
	        }
	        return s;
	    }
	 	
	 	
	 	/**
	 	 * Usando para abrir processo eletronico
	 	 * @param nrProtocolo
	 	 * @return
	 	 * @throws JsonParseException
	 	 * @throws JsonMappingException
	 	 * @throws ProcessoNaoEncontradoException
	 	 * @throws IOException
	 	 * @throws InterruptedException
	 	 */
	 	@PostMapping("/abrir-protocolo")
	    public ResponseEntity<RetornoDto<String>> enviarProtocolo(@RequestBody Integer nrProtocolo) throws JsonParseException, JsonMappingException, ProcessoNaoEncontradoException, IOException, InterruptedException {
			System.out.println("iniciando o abertura de protocolo");
	        String mensagem = processoVreService.enviarProtocolo(nrProtocolo);
		 	RetornoDto<String> re = new RetornoDto<String>();
		 	re.setResultado(mensagem);
		 	return new ResponseEntity<RetornoDto<String>>(re, HttpStatus.OK);			
	    }
	 
	 
	 	/**
	 	 * Ainda não utilizado
	 	 * @return
	 	 */
	 /*	@GetMapping("/total-por-situacao") 
	    public ResponseEntity<RetornoDto<List<String[]>>> contagemLicencasPorSituacao()  {
		 	List<String[]> resultado;
		 	RetornoDto<List<String[]>> re = new RetornoDto<List<String[]>>();
			try {
				resultado = processoVreService.contagemLicencasPorSituaacao();
				re.setResultado(resultado);
			} catch (SQLException e) {
				re.setDescricao(e.getMessage());
				re.setSituacao(false);
			}
			
		 	
		 	return new ResponseEntity<RetornoDto<List<String[]>>>(re, HttpStatus.OK);			
	    }*/
	 	
	 	/**
	 	 * usando para realizar consulta de protocolos
	 	 * @param protocolo
	 	 * @return
	 	 */
	 	@GetMapping("/{protocolo}") 
	    public ResponseEntity<RetornoDto<DtoLicenciamento>> consultarProtocolo(@PathVariable("protocolo") Integer protocolo) {
		 	DtoLicenciamento resultado;
		 	RetornoDto<DtoLicenciamento> re = new RetornoDto<DtoLicenciamento>();
			try {
				resultado = processoVreService.consultarProtocolo(protocolo);
				re.setResultado(resultado);
			} catch (ProcessoNaoEncontradoException e) {

				//e.printStackTrace();
				re.setDescricao(e.getMessage());
				re.setSituacao(false);
			}
			
		 	
		 	return new ResponseEntity<RetornoDto<DtoLicenciamento>>(re, HttpStatus.OK);			
	    }
	 	
	 	
	 
}