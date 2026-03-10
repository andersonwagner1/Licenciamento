package br.com.prefeitura.licenciamento.ws;


public class InscricaoWs {
	/**
	 * Retrona os dados da razao social, nome fantasai e numero do cmc da empresa
	 * @param cnpj
	 * @return
	 */
	public String[] consultaEmpresaAbacoPorCnpj(String cnpj){
		//System.out.println(cnpj);
		WsConsultarEmpresaporCNPJ cnpjEx = new WsConsultarEmpresaporCNPJ();
		WsConsultarEmpresaporCNPJSoapPort port = cnpjEx.getWsConsultarEmpresaporCNPJSoapPort();
		WsConsultarEmpresaporCNPJExecute parameters = new WsConsultarEmpresaporCNPJExecute();
		parameters.setNumerocnpj(cnpj);
	//	System.out.println(cnpj);
		WsConsultarEmpresaporCNPJExecuteResponse retorno = port.execute(parameters );
		
		
		String razoSocial = retorno.getSdtDadoscadastraisempresas().getRazaoSocial();
		String nomeFantasia = retorno.getSdtDadoscadastraisempresas().getNomeFantasia().isEmpty() ? razoSocial : retorno.getSdtDadoscadastraisempresas().getNomeFantasia();
		Long numero = retorno.getSdtDadoscadastraisempresas().getInscricaoMunicipal();
		String[] dados ={razoSocial, nomeFantasia,numero.toString()};
		return dados;
		
	}

}
