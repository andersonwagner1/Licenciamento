package br.com.prefeitura.licenciamento.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import br.com.prefeitura.licenciamento.main.ESituacao;

@Service
public class CnaeDao{
	
	public List<String[]> contagemLicencasPorSituacao() throws SQLException{
		OracleMobile pedOracle = new OracleMobile();
		StringBuffer sql = new StringBuffer();
		sql.append(" SELECT COUNT(*) as  total, IC_SITUACAO FROM JUCESP_LICENCIAMENTO GROUP BY IC_SITUACAO");
		

		try (Connection conn = pedOracle.conexao3();
				PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

			
			ResultSet rs = stmt.executeQuery();
			
			List<String[]> listaProcesso = new ArrayList<String[]>();
			while (rs.next()) {
				String[] texto = new String[6];
				texto[0] = rs.getString("total");
				texto[1] = rs.getString("IC_SITUACAO");
				listaProcesso.add(texto);

			}
			pedOracle.close();
			return listaProcesso;
		}
	}
	

	public List<String[]> listarSolicitacaoesAguardandoCarga() throws SQLException {
		OracleMobile pedOracle = new OracleMobile();
		StringBuffer sql = new StringBuffer();
		sql.append(" SELECT ID_SOLICITACAO, NR_PROTOCOLO, JSON FROM JUCESP_LICENCIAMENTO WHERE ROWNUM <= 500 and IC_SITUACAO = 'AGUARDAR' ORDER BY ID_SOLICITACAO");
		

		try (Connection conn = pedOracle.conexao3();
				PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

			
			ResultSet rs = stmt.executeQuery();
			
			List<String[]> listaProcesso = new ArrayList<String[]>();
			while (rs.next()) {
				
				String[] texto = new String[6];
				texto[0] = rs.getString("NR_PROTOCOLO");
				texto[1] = rs.getString("JSON");
				texto[2] = rs.getString("ID_SOLICITACAO");
				listaProcesso.add(texto);

			}
			pedOracle.close();
			return listaProcesso;
		}
	}
	
	OracleMobile pedOracle = new OracleMobile();

	public void alterarSituacao(String situacaoProcolo, String solicitacao, ESituacao icSituacao)	throws SQLException {
		StringBuffer sql = new StringBuffer();
		sql.append(" UPDATE JUCESP_LICENCIAMENTO  SET DS_OBSERVACAO = '"+ situacaoProcolo +"',  IC_SITUACAO = '" + icSituacao + "' WHERE ID_SOLICITACAO = " + solicitacao);
		pedOracle.execute(sql.toString());
		
	}
	
	

	
}
