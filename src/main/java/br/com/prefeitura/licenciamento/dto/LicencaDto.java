package br.com.prefeitura.licenciamento.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class LicencaDto {

    @JsonProperty("Ambito")
    private Integer ambito;

    @JsonProperty("DataEmissaoLicenca")
    private String dataEmissaoLicenca; // pode ser null

    @JsonProperty("DataProtocolo")
    private String dataProtocolo;

    @JsonProperty("DataValidadeLicenca")
    private String dataValidadeLicenca; // pode ser null

    @JsonProperty("Detalhe")
    private String detalhe;

    @JsonProperty("InformacoesComplementares")
    private List<InformacaoComplementarDto> informacoesComplementares;

    @JsonProperty("NumeroLicenca")
    private String numeroLicenca;

    @JsonProperty("NumeroProtocolo")
    private String numeroProtocolo;

    @JsonProperty("OrgaoLicenca")
    private OrgaoLicencaDto orgaoLicenca;
    
    

    @JsonProperty("Prazo")
    private Integer prazo;

    @JsonProperty("SituacaoLicenca")
    private List<SituacaoLicencaDto> situacaoLicenca;

    @JsonProperty("TipoLicenca")
    private TipoLicencaDto tipoLicenca;
    
    @JsonProperty("Risco")
    private RiscoDto risco;

	public Integer getAmbito() {
		return ambito;
	}

	public void setAmbito(Integer ambito) {
		this.ambito = ambito;
	}

	public String getDataEmissaoLicenca() {
		return dataEmissaoLicenca;
	}

	public void setDataEmissaoLicenca(String dataEmissaoLicenca) {
		this.dataEmissaoLicenca = dataEmissaoLicenca;
	}

	public String getDataProtocolo() {
		return dataProtocolo;
	}

	public void setDataProtocolo(String dataProtocolo) {
		this.dataProtocolo = dataProtocolo;
	}

	public String getDataValidadeLicenca() {
		return dataValidadeLicenca;
	}

	public void setDataValidadeLicenca(String dataValidadeLicenca) {
		this.dataValidadeLicenca = dataValidadeLicenca;
	}

	public String getDetalhe() {
		return detalhe;
	}

	public void setDetalhe(String detalhe) {
		this.detalhe = detalhe;
	}

	public List<InformacaoComplementarDto> getInformacoesComplementares() {
		return informacoesComplementares;
	}

	public void setInformacoesComplementares(
			List<InformacaoComplementarDto> informacoesComplementares) {
		this.informacoesComplementares = informacoesComplementares;
	}

	public String getNumeroLicenca() {
		return numeroLicenca;
	}

	public void setNumeroLicenca(String numeroLicenca) {
		this.numeroLicenca = numeroLicenca;
	}

	public String getNumeroProtocolo() {
		return numeroProtocolo;
	}

	public void setNumeroProtocolo(String numeroProtocolo) {
		this.numeroProtocolo = numeroProtocolo;
	}

	public OrgaoLicencaDto getOrgaoLicenca() {
		return orgaoLicenca;
	}

	public void setOrgaoLicenca(OrgaoLicencaDto orgaoLicenca) {
		this.orgaoLicenca = orgaoLicenca;
	}

	public Integer getPrazo() {
		return prazo;
	}

	public void setPrazo(Integer prazo) {
		this.prazo = prazo;
	}


	

	public List<SituacaoLicencaDto> getSituacaoLicenca() {
		return situacaoLicenca;
	}

	public void setSituacaoLicenca(List<SituacaoLicencaDto> situacaoLicenca) {
		this.situacaoLicenca = situacaoLicenca;
	}

	public TipoLicencaDto getTipoLicenca() {
		return tipoLicenca;
	}

	public void setTipoLicenca(TipoLicencaDto tipoLicenca) {
		this.tipoLicenca = tipoLicenca;
	}

	public RiscoDto getRisco() {
		return risco;
	}

	public void setRisco(RiscoDto risco) {
		this.risco = risco;
	}

 
}
