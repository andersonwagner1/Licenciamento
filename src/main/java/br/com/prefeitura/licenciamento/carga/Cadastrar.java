package br.com.prefeitura.licenciamento.carga;
/*
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.prefeitura.licenciamento.dao.CnaeDao;
import br.com.prefeitura.licenciamento.dao.GravarBanco;
import br.com.prefeitura.licenciamento.dto.AtividadeAuxiliarDto;
import br.com.prefeitura.licenciamento.dto.LicencaDto;
import br.com.prefeitura.licenciamento.dto.SolicitacaoLicencaDto;
import br.com.prefeitura.licenciamento.main.ESituacao;
import br.com.prefeitura.licenciamento.model.JucespCnaeProcesso;
import br.com.prefeitura.licenciamento.model.JucespCnaeProcessoId;

import com.fasterxml.jackson.databind.ObjectMapper;
*/
public class Cadastrar {
	
	
	
	/*
	private void realizarCargaCnae() throws SQLException{
		CnaeDao daoCnae = new CnaeDao();
		// procurar o que estão aguardando para carregar
		List<String[]> listarSolicitacaoAguardando = daoCnae.listarSolicitacaoesAguardandoCarga();

		ObjectMapper objectMapper = new ObjectMapper();
		List<JucespCnaeProcesso> cnaeJucesp = new ArrayList<JucespCnaeProcesso>();
		// metodo para pecorrer a lista que estão sendo aguardando processo
		try {
			for (String[] solicitacaoIdAguardando : listarSolicitacaoAguardando) {
				SolicitacaoLicencaDto solicitacaoLicencaDto = objectMapper.readValue(solicitacaoIdAguardando[1],	SolicitacaoLicencaDto.class);
					// procurar os dados que tem cnae que esta na situação alta
				if (solicitacaoLicencaDto.getLicencas() != null) {
					for (LicencaDto licenca : solicitacaoLicencaDto.getLicencas()) {

						// se houver um processo que esta com alta, então
						// adicionar na lista de pendencia						
						if (licenca.getRisco().getDescricao().equals("Alto") && licenca.getOrgaoLicenca().getCodigo() == 4){
									
									JucespCnaeProcessoId id = new JucespCnaeProcessoId();
									id.setCdCnae(licenca.getDetalhe().replace("-","").replace("/", ""));
									id.setDsProtocoloJucesp(solicitacaoIdAguardando[2]);//ID SOLICITACAO
									
									
									
									
									JucespCnaeProcesso processo = verificarSeProcessoEstaSelecionadoParaLicenciamento(id, solicitacaoLicencaDto.getEstabelecimento().getAtividadeAuxiliares());
									
									
									
									
									cnaeJucesp.add(processo);
								}
							}
							daoCnae.alterarSituacao(solicitacaoLicencaDto.getSituacoesSolicitacao().get(0).getDescricao(), solicitacaoIdAguardando[2], ESituacao.ANALISADO);
						}else{
							daoCnae.alterarSituacao(solicitacaoLicencaDto.getSituacoesSolicitacao().get(0).getDescricao(), solicitacaoIdAguardando[2], ESituacao.NAO_TEM_LICENCA);
						}
						
						
					}

				} catch (Exception e) {
					e.printStackTrace();
				}
				
				GravarBanco gravar = new GravarBanco();
				gravar.atualizarDadosEmpresa(cnaeJucesp);
		
	}*/
/*
	private JucespCnaeProcesso verificarSeProcessoEstaSelecionadoParaLicenciamento(JucespCnaeProcessoId id , List<AtividadeAuxiliarDto> atividadeAuxiliares) {
		JucespCnaeProcesso processo = new JucespCnaeProcesso();
		processo.setId(id);	
		//POCRUA SE O CNAE ESTA SELECIONADO PARA LICENCIAMNETO
		for(AtividadeAuxiliarDto atividade : atividadeAuxiliares){
			if(atividade.getCodigo().equals(id.getCdCnae())){
				if(!atividade.getSelecionadaParaLicenciamento()){
					processo.setDsNumeroProcesso("NAO CARREGAR");
				}
			}
		}
		return processo;
	}
*/
}
