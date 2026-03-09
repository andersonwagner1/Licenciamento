package br.com.prefeitura.licenciamento.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class InformacaoImovelDto {

    @JsonProperty("AreaImovel")
    private Double areaImovel;

    @JsonProperty("AreaEstabelecimento")
    private Double areaEstabelecimento;

    @JsonProperty("AreaTerreno")
    private Double areaTerreno;

    @JsonProperty("ComprimentoTestada")
    private Double comprimentoTestada;

    @JsonProperty("NumeroFuncionario")
    private Integer numeroFuncionario;

    @JsonProperty("ResponsavelInformacao")
    private ResponsavelInformacaoDto responsavelInformacao;

	public Double getAreaImovel() {
		return areaImovel;
	}

	public void setAreaImovel(Double areaImovel) {
		this.areaImovel = areaImovel;
	}

	public Double getAreaEstabelecimento() {
		return areaEstabelecimento;
	}

	public void setAreaEstabelecimento(Double areaEstabelecimento) {
		this.areaEstabelecimento = areaEstabelecimento;
	}

	public Double getAreaTerreno() {
		return areaTerreno;
	}

	public void setAreaTerreno(Double areaTerreno) {
		this.areaTerreno = areaTerreno;
	}

	public Double getComprimentoTestada() {
		return comprimentoTestada;
	}

	public void setComprimentoTestada(Double comprimentoTestada) {
		this.comprimentoTestada = comprimentoTestada;
	}

	public Integer getNumeroFuncionario() {
		return numeroFuncionario;
	}

	public void setNumeroFuncionario(Integer numeroFuncionario) {
		this.numeroFuncionario = numeroFuncionario;
	}

	public ResponsavelInformacaoDto getResponsavelInformacao() {
		return responsavelInformacao;
	}

	public void setResponsavelInformacao(
			ResponsavelInformacaoDto responsavelInformacao) {
		this.responsavelInformacao = responsavelInformacao;
	}

    
}
