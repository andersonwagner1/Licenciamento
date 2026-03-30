package br.com.prefeitura.licenciamento.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
public class SituacaoLicencaEntity {
    @JsonProperty("CPFResponsavel")
    private String cPFResponsavel;

    @JsonProperty("Codigo")
    private String codigo;

    @JsonProperty("Descricao")
    private String descricao;

    @JsonProperty("data")
    private String data;

    public String getCPFResponsavel() {
        return cPFResponsavel;
    }

    public void setCPFResponsavel(String cPFResponsavel) {
        this.cPFResponsavel = cPFResponsavel;
    }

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

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }
}

