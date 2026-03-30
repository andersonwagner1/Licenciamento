package br.com.prefeitura.licenciamento.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
public class ItemInformacao {
    @JsonProperty("TipoInformacao")
    private TipoInformacao tipoInformacao;

    @JsonProperty("Codigo")
    private String codigo;

    @JsonProperty("Descricao")
    private String descricao;

    @JsonProperty("Complemento")
    private Object complemento;

    @JsonProperty("Resposta")
    private String resposta;

    public TipoInformacao getTipoInformacao() {
        return tipoInformacao;
    }

    public void setTipoInformacao(TipoInformacao tipoInformacao) {
        this.tipoInformacao = tipoInformacao;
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

    public Object getComplemento() {
        return complemento;
    }

    public void setComplemento(Object complemento) {
        this.complemento = complemento;
    }

    public String getResposta() {
        return resposta;
    }

    public void setResposta(String resposta) {
        this.resposta = resposta;
    }
}

