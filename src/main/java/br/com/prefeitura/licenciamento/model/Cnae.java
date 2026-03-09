package br.com.prefeitura.licenciamento.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

//projetos 
//IMPORTAR-VRE
//IMPPORT-MEI 

@Entity
@Table(name="JUCESP_CNAE")
public class Cnae {
	
	@Id
	@Column(name="CD_CNAE")
	private String cdCnae;
	
	@Column(name="DS_DESCRICAO")
	private String dsDescricao;

	public String getCdCnae() {
		return cdCnae;
	}

	public void setCdCnae(String cdCnae) {
		this.cdCnae = cdCnae;
	}

	public String getDsDescricao() {
		return dsDescricao;
	}

	public void setDsDescricao(String dsDescricao) {
		this.dsDescricao = dsDescricao;
	}

	
	
}