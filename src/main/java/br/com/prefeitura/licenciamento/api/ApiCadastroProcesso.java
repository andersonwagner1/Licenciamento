package br.com.prefeitura.licenciamento.api;



import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;




import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ApiCadastroProcesso extends ApiCallSolar {
    
    public ApiCadastroProcesso() {
        super("https://eprocesso-hmg.diadema.sp.gov.br/solarbpm-integracao/processo");
    	
    	//super("https://eprocesso.diadema.sp.gov.br:443/solarbpm-integracao/processo");
    }
    
    
    public  static void main(String args[]) throws IOException, InterruptedException{
    	//ApiCadastroProcesso o = new ApiCadastroProcesso();
    	//o.cadastrarProcessoVigilancia("[Portal] LICENÇA SANITÁRIA - PESSOA JURÍDICA (ESTABELECIMENTO)\nInscrição Mobiliária (CCM): {ccm}\nCNAE: {cnae} - {descricao}");
    }
 
    
    public String[] cadastrarProcessoVigilancia(boolean registroNovo, String protocolo, String endereco, String interessado, String cmc, String cnae, String descricaoCnae, String telefone, String email) throws IOException, InterruptedException {
    
		List<String> listaInteressados = new ArrayList<String>();
		listaInteressados.add(interessado);
		StringBuilder response = new StringBuilder();
		
		int i = 1;
		do{
			
			String tituloAssunto = "[Sistema] RENOVACAO LICENÇA SANITÁRIA - PESSOA JURÍDICA (ESTABELECIMENTO)\n";
			String codigoAssunto = "3325";//HOMOLOGAÇÃO
			//String codigoAssunto = "20";//PRODUÇÃO
			
			
			if(registroNovo){
				tituloAssunto = "[Sistema] LICENÇA SANITÁRIA - PESSOA JURÍDICA (ESTABELECIMENTO)\n";
				codigoAssunto = "3333"; //homologação
				//codigoAssunto = "21";//PRODUÇÃO;
			}
			
			
			String assuntoT = tituloAssunto
					+ "Inscrição Mobiliária (CCM): " + cmc + "\n"
					+ "CNAE: " + cnae +" -" + descricaoCnae + "\n"
					+ "PROTOCOLO JUCESP: " + protocolo + "\n"
					+ "Endereço: " + endereco + "\n"
					+ "Telefone: " + telefone + "\n"
					+ "E-mail: " + email + "\n";
			
    		Map<String, Object> params = new HashMap<>();
    		params.put("cdClasse", codigoAssunto);
    		params.put("cdControleAcesso","1");
    		params.put("deAssunto", assuntoT);
    		params.put("flCadastroForaFilaTrabalho", "N");
    		params.put("interessados", listaInteressados);
    		params.put("sgOrgaoUnidadeAbertura", "PMDI");
    		params.put("sgUnidadeAbertura", "SS-412"); //gp-1 para teste //SS-421 PARA PRODUÇÃO

    		response = executar(params, "POST");
    		
    		//Quando não encontra o interessado
    		if(response.indexOf("Interessado(s)([") > 0){
    			return new String[] {"CADASTRAR","INTERESSADO"};
    		}
    		
    		//System.out.println(response.toString()); // para visualizar o script

			boolean teveErro = response.toString().contains("error");

			if (!teveErro) {
    			System.out.println("Sucesso ao cadastrar na tentativa " + i + "/5");
    			return processarResposta(response);
			}

			// Se chegou aqui, é porque houve erro. Vamos tratar as tentativas:
			if (i < 5) {
    			System.out.println("Erro ao tentar cadastrar, tentando novamente " + i + " de 5");
    			Thread.sleep(2000); 
			} else {
    			// Caso seja a última tentativa (i == 5)
    			System.out.println("Houve 5 tentativas para cadastrar o processo. Tente subir manualmente.");
    			System.out.println("Detalhes do erro: " + response.toString());
    			return null;
			}
    		
    		/*if(i == 5){
				if(response.toString().contains("error")){
    			System.out.println("Houve 5 tentativa para cadastrar o processo, tente subir manualmente");
    			System.out.println(response.toString());	
				return null;
				}else{
					return processarResposta(response);
				}
    			
    		}else{
    			if(response.toString().contains("error")){
    				System.out.println("erro ao tentar cadastrar no solar, tentando novamente " + i +" de 5");
    				Thread.sleep(2000);	
    			}else{
    				System.out.println("Sucesso ao cadastrar na tentativa " + i +"/5");
    			}
    		}*/
			
    		i++;
    		
		}while(response.toString().contains("error") == true);
    		
    		System.out.println(response);
    		return processarResposta(response);
    	}

    
    
	
    
    private String[] processarResposta(StringBuilder response) throws IOException {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            @SuppressWarnings("unchecked")
			Map<String, String> resposta = objectMapper.readValue(response.toString(), Map.class);
            //return "Processo cadastrado com sucesso! ID: " + resposta.get("id") + ", Número: " + resposta.get("numeroProcesso");
            return new String[] {resposta.get("numeroProcesso"), resposta.get("id")};
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return new String[] {"Erro ao processar resposta: " + e.getMessage(), "ERRO"};
        }
    }
}
