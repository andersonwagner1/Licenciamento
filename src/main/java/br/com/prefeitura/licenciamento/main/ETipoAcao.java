package br.com.prefeitura.licenciamento.main;

public enum ETipoAcao {
	INCLUSAO,
	RENOVACAO,
	LICENCIADO,  // REALIZAR UMA AÇÃO POIS O CNAE É DE ALTO RISCO
	NAO_LICENCIADO, //NÃO REALIZAR NENHUMA AÇÃO, POIS É BAIXO RISCO
	VERIFICAR_ACAO, //realizar a verificação se pode ser licenciado ou não
	DUPLICADO, //quando uma solicitação ja foi aberta em outro momento
	LICENCA

}
