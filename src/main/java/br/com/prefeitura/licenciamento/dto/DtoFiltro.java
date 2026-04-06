package br.com.prefeitura.licenciamento.dto;

import java.util.Date;

import br.com.prefeitura.licenciamento.main.ESituacao;

public class DtoFiltro {
	private Date dtInicial;
	private Date dtFinal;
	private String nrProtocolo;
	private String nrCnpj;
	private ESituacao icSituacao;

	public Date getDtInicial() {
		return dtInicial;
	}

	public void setDtInicial(Date dtInicial) {
		this.dtInicial = dtInicial;
	}

	public Date getDtFinal() {
		return dtFinal;
	}

	public void setDtFinal(Date dtFinal) {
		this.dtFinal = dtFinal;
	}

	public String getNrProtocolo() {
		return nrProtocolo;
	}

	public void setNrProtocolo(String nrProtocolo) {
		this.nrProtocolo = nrProtocolo;
	}

	public String getNrCnpj() {
		return nrCnpj;
	}

	public void setNrCnpj(String nrCnpj) {
		this.nrCnpj = nrCnpj;
	}

	public ESituacao getIcSituacao() {
		return icSituacao;
	}

	public void setIcSituacao(ESituacao icSituacao) {
		this.icSituacao = icSituacao;
	}
	
	

}