package br.com.prefeitura.licenciamento.model;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import jakarta.persistence.Id;

import jakarta.persistence.Table;


@Entity
@Table(name="JUCESP_LICENCIAMENTO_LOG")
public class JucepsLicenciamentoLog {

	@Id
	@Column(name = "dtLeitura") 
	private Date id;


	@Column(name = "dsSituacao") 
	private String dsSituacao;


	public Date getId() {
		return id;
	}


	public void setId(Date id) {
		this.id = id;
	}


	public String getDsSituacao() {
		return dsSituacao;
	}


	public void setDsSituacao(String dsSituacao) {
		this.dsSituacao = dsSituacao;
	}
	


	
	

}


