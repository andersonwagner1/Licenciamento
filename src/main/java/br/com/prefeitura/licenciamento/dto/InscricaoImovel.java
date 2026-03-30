package br.com.prefeitura.licenciamento.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
public class InscricaoImovel {
    @JsonProperty("TipoInscricaoImovel")
    private TipoInscricaoImovel tipoInscricaoImovel;

    @JsonProperty("Principal")
    private String principal;

    @JsonProperty("InscricaoImovel")
    private String inscricaoImovel;

    public TipoInscricaoImovel getTipoInscricaoImovel() {
        return tipoInscricaoImovel;
    }

    public void setTipoInscricaoImovel(TipoInscricaoImovel tipoInscricaoImovel) {
        this.tipoInscricaoImovel = tipoInscricaoImovel;
    }

    public String getPrincipal() {
        return principal;
    }

    public void setPrincipal(String principal) {
        this.principal = principal;
    }

    public String getInscricaoImovel() {
        return inscricaoImovel;
    }

    public void setInscricaoImovel(String inscricaoImovel) {
        this.inscricaoImovel = inscricaoImovel;
    }
}

