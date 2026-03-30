package br.com.prefeitura.licenciamento.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AtividadeAuxiliar {
    @JsonProperty("Codigo")
    private String codigo;

    @JsonProperty("Descricao")
    private String descricao;

    @JsonProperty("Principal")
    private String principal;

    @JsonProperty("SelecionadaParaLicenciamento")
    private String selecionadaParaLicenciamento;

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

    public String getPrincipal() {
        return principal;
    }

    public void setPrincipal(String principal) {
        this.principal = principal;
    }

    public String getSelecionadaParaLicenciamento() {
        return selecionadaParaLicenciamento;
    }

    public void setSelecionadaParaLicenciamento(String selecionadaParaLicenciamento) {
        this.selecionadaParaLicenciamento = selecionadaParaLicenciamento;
    }
}

