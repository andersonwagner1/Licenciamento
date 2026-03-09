package br.com.prefeitura.licenciamento.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class InscricaoSetorQuadraLotesDto {

    @JsonProperty("TipoInscricaoImovel")
    private TipoInscricaoImovelDto tipoInscricaoImovel;

    @JsonProperty("Principal")
    private Boolean principal;

    @JsonProperty("InscricaoImovel")
    private String inscricaoImovel;

	public TipoInscricaoImovelDto getTipoInscricaoImovel() {
		return tipoInscricaoImovel;
	}

	public void setTipoInscricaoImovel(TipoInscricaoImovelDto tipoInscricaoImovel) {
		this.tipoInscricaoImovel = tipoInscricaoImovel;
	}

	public Boolean getPrincipal() {
		return principal;
	}

	public void setPrincipal(Boolean principal) {
		this.principal = principal;
	}

	public String getInscricaoImovel() {
		return inscricaoImovel;
	}

	public void setInscricaoImovel(String inscricaoImovel) {
		this.inscricaoImovel = inscricaoImovel;
	}

    
}
