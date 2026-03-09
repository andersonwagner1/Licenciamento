package br.com.prefeitura.licenciamento.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ResultadoDto {

    @JsonProperty("CodigoResultado")
    private Integer codigoResultado;

    @JsonProperty("DescricaoResultado")
    private String descricaoResultado;

    @JsonProperty("MensagemResultado")
    private String mensagemResultado;

	public Integer getCodigoResultado() {
		return codigoResultado;
	}

	public void setCodigoResultado(Integer codigoResultado) {
		this.codigoResultado = codigoResultado;
	}

	public String getDescricaoResultado() {
		return descricaoResultado;
	}

	public void setDescricaoResultado(String descricaoResultado) {
		this.descricaoResultado = descricaoResultado;
	}

	public String getMensagemResultado() {
		return mensagemResultado;
	}

	public void setMensagemResultado(String mensagemResultado) {
		this.mensagemResultado = mensagemResultado;
	}

    
}
