package br.com.prefeitura.licenciamento.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
public class LicencaEntity {
    @JsonProperty("Ambito")
    private String ambito;

    @JsonProperty("DataEmissaoLicenca")
    private String dataEmissaoLicenca;

    @JsonProperty("DataProtocolo")
    private String dataProtocolo;

    @JsonProperty("DataValidadeLicenca")
    private String dataValidadeLicenca;

    @JsonProperty("Detalhe")
    private String detalhe;

    @JsonProperty("InformacoesComplementares")
    private InformacoesComplementares informacoesComplementares;

    @JsonProperty("NumeroLicenca")
    private String numeroLicenca;

    @JsonProperty("NumeroProtocolo")
    private String numeroProtocolo;

    @JsonProperty("OrgaoLicenca")
    private OrgaoLicenca orgaoLicenca;

    @JsonProperty("Prazo")
    private String prazo;

    @JsonProperty("Risco")
    private Risco risco;

    @JsonProperty("SituacaoLicenca")
    private SituacaoLicenca situacaoLicenca;

    public String getAmbito() {
        return ambito;
    }

    public void setAmbito(String ambito) {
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

    public InformacoesComplementares getInformacoesComplementares() {
        return informacoesComplementares;
    }

    public void setInformacoesComplementares(InformacoesComplementares informacoesComplementares) {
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

    public OrgaoLicenca getOrgaoLicenca() {
        return orgaoLicenca;
    }

    public void setOrgaoLicenca(OrgaoLicenca orgaoLicenca) {
        this.orgaoLicenca = orgaoLicenca;
    }

    public String getPrazo() {
        return prazo;
    }

    public void setPrazo(String prazo) {
        this.prazo = prazo;
    }

    public Risco getRisco() {
        return risco;
    }

    public void setRisco(Risco risco) {
        this.risco = risco;
    }

    public SituacaoLicenca getSituacaoLicenca() {
        return situacaoLicenca;
    }

    public void setSituacaoLicenca(SituacaoLicenca situacaoLicenca) {
        this.situacaoLicenca = situacaoLicenca;
    }
}

