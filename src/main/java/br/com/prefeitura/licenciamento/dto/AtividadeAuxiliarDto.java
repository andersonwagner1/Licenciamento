package br.com.prefeitura.licenciamento.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AtividadeAuxiliarDto {

    @JsonProperty("Codigo")
    private String codigo;

    @JsonProperty("Descricao")
    private String descricao;

    @JsonProperty("Principal")
    private Boolean principal;

    @JsonProperty("SelecionadaParaLicenciamento")
    private Boolean selecionadaParaLicenciamento;

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Boolean getPrincipal() {
		return principal;
	}

	public void setPrincipal(Boolean principal) {
		this.principal = principal;
	}

	public Boolean getSelecionadaParaLicenciamento() {
		return selecionadaParaLicenciamento;
	}

	public void setSelecionadaParaLicenciamento(Boolean selecionadaParaLicenciamento) {
		this.selecionadaParaLicenciamento = selecionadaParaLicenciamento;
	}

   
    
}
