package br.com.prefeitura.licenciamento.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
@JsonIgnoreProperties(ignoreUnknown = true)
public class SituacaoSolicitacaoEntity {
    @JsonProperty("CPFResponsavel")
    private String cPFResponsavel;

    @JsonProperty("Codigo")
    private String codigo;

    @JsonProperty("Data")
    private Object data;

    @JsonProperty("Descricao")
    private String descricao;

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

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}

