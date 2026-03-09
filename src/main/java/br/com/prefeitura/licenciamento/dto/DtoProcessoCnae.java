package br.com.prefeitura.licenciamento.dto;

import br.com.prefeitura.licenciamento.main.ETipoAcao;


public class DtoProcessoCnae {	
	private String numeroProcesso;
	private String dsCnae;
	private String cdCnae;
	private ETipoAcao icAcao;
	
	public String getNumeroProcesso() {
		return numeroProcesso;
	}
	public void setNumeroProcesso(String numeroProcesso) {
		this.numeroProcesso = numeroProcesso;
	}
	public String getDsCnae() {
		return dsCnae;
	}
	public void setDsCnae(String dsCnae) {
		this.dsCnae = dsCnae;
	}
	public String getCdCnae() {
		return cdCnae;
	}
	public void setCdCnae(String cdCnae) {
		this.cdCnae = cdCnae;
	}
	public ETipoAcao getIcAcao() {
		return icAcao;
	}
	public void setIcAcao(ETipoAcao icAcao) {
		this.icAcao = icAcao;
	}
	
	
 
}
