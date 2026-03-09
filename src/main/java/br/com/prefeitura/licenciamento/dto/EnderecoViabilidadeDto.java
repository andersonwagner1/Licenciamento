package br.com.prefeitura.licenciamento.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class EnderecoViabilidadeDto {

    @JsonProperty("TipoLogradouro")
    private TipoLogradouroDto tipoLogradouro;

    @JsonProperty("Logradouro")
    private String logradouro;

    @JsonProperty("Numero")
    private String numero;

    @JsonProperty("Complementos")
    private List<ComplementoDto> complementos;

    @JsonProperty("Bairro")
    private String bairro;

    @JsonProperty("CEP")
    private String cep;

    @JsonProperty("Municipio")
    private MunicipioDto municipio;

    @JsonProperty("UF")
    private String uf;

    @JsonProperty("Referencia")
    private String referencia;

    @JsonProperty("ResponsavelInformacao")
    private ResponsavelInformacaoDto responsavelInformacao;

    @JsonProperty("InscricaoSetorQuadraLotes")
    private List<InscricaoSetorQuadraLotesDto> inscricaoSetorQuadraLotes;

	public TipoLogradouroDto getTipoLogradouro() {
		return tipoLogradouro;
	}

	public void setTipoLogradouro(TipoLogradouroDto tipoLogradouro) {
		this.tipoLogradouro = tipoLogradouro;
	}

	public String getLogradouro() {
		return logradouro;
	}

	public void setLogradouro(String logradouro) {
		this.logradouro = logradouro;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public List<ComplementoDto> getComplementos() {
		return complementos;
	}

	public void setComplementos(List<ComplementoDto> complementos) {
		this.complementos = complementos;
	}

	public String getBairro() {
		return bairro;
	}

	public void setBairro(String bairro) {
		this.bairro = bairro;
	}

	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}

	public MunicipioDto getMunicipio() {
		return municipio;
	}

	public void setMunicipio(MunicipioDto municipio) {
		this.municipio = municipio;
	}

	public String getUf() {
		return uf;
	}

	public void setUf(String uf) {
		this.uf = uf;
	}

	public String getReferencia() {
		return referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public ResponsavelInformacaoDto getResponsavelInformacao() {
		return responsavelInformacao;
	}

	public void setResponsavelInformacao(
			ResponsavelInformacaoDto responsavelInformacao) {
		this.responsavelInformacao = responsavelInformacao;
	}

	public List<InscricaoSetorQuadraLotesDto> getInscricaoSetorQuadraLotes() {
		return inscricaoSetorQuadraLotes;
	}

	public void setInscricaoSetorQuadraLotes(
			List<InscricaoSetorQuadraLotesDto> inscricaoSetorQuadraLotes) {
		this.inscricaoSetorQuadraLotes = inscricaoSetorQuadraLotes;
	}

   
    
}
