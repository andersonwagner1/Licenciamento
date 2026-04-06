package br.com.prefeitura.licenciamento.api;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import br.com.prefeitura.licenciamento.dto.SolicitacaoLicencaDTO;



public class ApiCadastroInteressado extends ApiCallSolar {

    public ApiCadastroInteressado() {
        super("https://eprocesso-hmg.diadema.sp.gov.br:443/solarbpm-integracao/interessado");
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        ApiCadastroInteressado api = new ApiCadastroInteressado();

        // Exemplo de cadastro de interessado
        Map<String, Object> endereco = new HashMap<>();
        endereco.put("cdMunicipio", 3550308);
        endereco.put("deBairro", "Centro");
        endereco.put("deComplemento", "Sala 10");
        endereco.put("deEmail", "empresa@exemplo.com");
        endereco.put("nmLogradouro", "Rua das Flores");
        endereco.put("nuCep", "09910000");
        endereco.put("nuFax", "1122223333");
        endereco.put("nuNumero", 123);
        endereco.put("nuTelefoneCelular", "11999998888");
        endereco.put("nuTelefoneComercial", "1133334444");
        endereco.put("nuTelefoneResidencial", "1144445555");

        Map<String, Object> params = new HashMap<>();
        params.put("deComplemento", "Próximo à prefeitura");
        params.put("deContato", "Maria Souza");
        params.put("deNacionalidade", "Brasileira");
        params.put("endereco", endereco);
        params.put("nmFantasia", "Minha Empresa LTDA999");
        params.put("nmInteressado", "Minha Empresa LTD99");
        params.put("nuCpfCnpj", "04991821000198");
        params.put("nuRg", "");
        params.put("tpInteressado", "J"); // J = Jurídico, F = Físico (exemplo)

        String resposta = api.cadastrarInteressado(params);
        if(resposta.equals("No content to map due to end-of-input")){
        	System.out.println("Resposta final: " + resposta);
        }else{
        	
        }
        
    }

    private String cadastrarInteressado(Map<String, Object> params) throws IOException, InterruptedException {
        StringBuilder response = new StringBuilder();
        int tentativas = 1;

        do {
           response = executar(params, "POST");
            System.out.println(response);
            if (tentativas == 5) {
                System.out.println("Houve 5 tentativas para cadastrar o interessado. Verifique manualmente.");
                System.out.println(response);
                return null;
            } else if (response.toString().contains("error")) {
                System.out.println("Erro ao cadastrar interessado. Tentando novamente (" + tentativas + "/5)...");
                Thread.sleep(2000);
            } else {
                System.out.println("Sucesso ao cadastrar interessado na tentativa " + tentativas + "/5");
            }
            tentativas++;
        } while (response.toString().contains("error"));

        System.out.println("Resposta da API: " + response);
        if(response.toString().equals("No content to map due to end-of-input")){
        	return "sucesso";
        }else{
        	return response.toString();
        }
    }

	public boolean cadastrarInteressado(SolicitacaoLicencaDTO e, String[] dadosExtras) throws IOException, InterruptedException {

        

		 String[] partes = e.getSolicitante().getEmail().split("\\|");
		 String email = partes[0];
	        // Verifica se existe a segunda parte (o e-mail)
	        if (partes.length > 1) {
	             email = partes[1];  
	        } 
		
        // Exemplo de cadastro de interessado
        Map<String, Object> endereco = new HashMap<>();
        endereco.put("deBairro", e.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().get(0).getBairro());
        //if(e.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().getComplementos().size()>0){
        //Removido o Complemento pois não sei como tratar isso, como é um campo não é importante estou ignorando por euqnanto	
        endereco.put("deComplemento", "");//e.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().get(0).getComplementos() +" " +  e.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().get(0).getComplementos());
        //}
        endereco.put("deEmail", email);
        endereco.put("nmLogradouro", e.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().get(0).getLogradouro());
        endereco.put("nuCep", e.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().get(0).getCEP());
      //  endereco.put("nuFax",);
      endereco.put("cdMunicipio",3513801); //e.getEstabelecimento().getEnderecosViabilidade().get(0).getMunicipio().getCodigo());
        endereco.put("nuNumero", e.getEstabelecimento().getEnderecosViabilidade().getEnderecoViabilidade().get(0).getNumero());
        endereco.put("nuTelefoneCelular", e.getSolicitante().getTelefone());
        //endereco.put("nuTelefoneComercial", "1133334444");
        //endereco.put("nuTelefoneResidencial", "1144445555");

        Map<String, Object> params = new HashMap<>();
       // params.put("deComplemento", "");
        //params.put("deContato", "Maria Souza");
        params.put("deNacionalidade", "Brasileira");
        params.put("endereco", endereco);
        params.put("nmFantasia", dadosExtras[0]);
        params.put("nmInteressado", dadosExtras[1].isEmpty() ? dadosExtras[0] : dadosExtras[1]);
        params.put("nuCpfCnpj", e.getCNPJ());
        //params.put("nuRg", "");
        params.put("tpInteressado", "J"); // J = Jurídico, F = Físico (exemplo)

        ;
		String resposta = cadastrarInteressado(params);
        if(resposta.equals("No content to map due to end-of-input")){
        	System.out.println("Resposta final: " + resposta);
            return false;
        }else{
        	System.out.println("Falha em realizar o cadastro de interessados: " + resposta); 
            return true;       	
        }

	}

   /* private String processarResposta(StringBuilder response) throws IOException {
        try {
            ObjectMapper mapper = new ObjectMapper();
            @SuppressWarnings("unchecked")
            Map<String, Object> resposta = mapper.readValue(response.toString(), Map.class);

            // Ajuste conforme o retorno real da API
            return "ID: " + resposta.get("id") + " | Nome: " + resposta.get("nmInteressado");
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return "Erro ao processar resposta: " + e.getMessage();
        }
    }*/
}
