package br.com.prefeitura.licenciamento.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CnaeDto {

    @JsonProperty("Codigo")
    private Integer codigo;

    @JsonProperty("Descricao")
    private String descricao;

    @JsonProperty("Principal")
    private Boolean principal;

    @JsonProperty("ExercidaNoLocal")
    private Boolean exercidaNoLocal;

    @JsonProperty("SelecionadaParaLicenciamento")
    private Boolean selecionadaParaLicenciamento;
    
    private String risco; //adicionado para controle

	public Integer getCodigo() {
		return codigo;
	}

	public void setCodigo(Integer codigo) {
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

	public Boolean getExercidaNoLocal() {
		return exercidaNoLocal;
	}

	public void setExercidaNoLocal(Boolean exercidaNoLocal) {
		this.exercidaNoLocal = exercidaNoLocal;
	}

	public Boolean getSelecionadaParaLicenciamento() {
		return selecionadaParaLicenciamento;
	}

	public void setSelecionadaParaLicenciamento(Boolean selecionadaParaLicenciamento) {
		this.selecionadaParaLicenciamento = selecionadaParaLicenciamento;
	}

	public String getRisco() {
		return risco;
	}

	public void setRisco(String risco) {
		this.risco = risco;
	}

  
}
