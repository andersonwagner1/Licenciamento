package br.com.prefeitura.licenciamento.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
public class EnderecoViabilidade {
    @JsonProperty("TipoLogradouro")
    private TipoLogradouro tipoLogradouro;

    @JsonProperty("Logradouro")
    private String logradouro;

    @JsonProperty("Numero")
    private String numero;

    @JsonProperty("Complementos")
    private Object complementos;

    @JsonProperty("Bairro")
    private String bairro;

    @JsonProperty("CEP")
    private String cEP;

    @JsonProperty("Municipio")
    private Municipio municipio;

    @JsonProperty("UF")
    private String uF;

    @JsonProperty("Referencia")
    private Object referencia;

    @JsonProperty("ResponsavelInformacao")
    private ResponsavelInformacao responsavelInformacao;

    @JsonProperty("InscricaoSetorQuadraLotes")
    private InscricaoSetorQuadraLotes inscricaoSetorQuadraLotes;

    public TipoLogradouro getTipoLogradouro() {
        return tipoLogradouro;
    }

    public void setTipoLogradouro(TipoLogradouro tipoLogradouro) {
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

    public Object getComplementos() {
        return complementos;
    }

    public void setComplementos(Object complementos) {
        this.complementos = complementos;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCEP() {
        return cEP;
    }

    public void setCEP(String cEP) {
        this.cEP = cEP;
    }

    public Municipio getMunicipio() {
        return municipio;
    }

    public void setMunicipio(Municipio municipio) {
        this.municipio = municipio;
    }

    public String getUF() {
        return uF;
    }

    public void setUF(String uF) {
        this.uF = uF;
    }

    public Object getReferencia() {
        return referencia;
    }

    public void setReferencia(Object referencia) {
        this.referencia = referencia;
    }

    public ResponsavelInformacao getResponsavelInformacao() {
        return responsavelInformacao;
    }

    public void setResponsavelInformacao(ResponsavelInformacao responsavelInformacao) {
        this.responsavelInformacao = responsavelInformacao;
    }

    public InscricaoSetorQuadraLotes getInscricaoSetorQuadraLotes() {
        return inscricaoSetorQuadraLotes;
    }

    public void setInscricaoSetorQuadraLotes(InscricaoSetorQuadraLotes inscricaoSetorQuadraLotes) {
        this.inscricaoSetorQuadraLotes = inscricaoSetorQuadraLotes;
    }
}

