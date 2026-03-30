package br.com.prefeitura.licenciamento.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
public class InformacoesComplementares {
    @JsonProperty("ItemInformacao")
    private Object itemInformacao;

    public Object getItemInformacao() {
        return itemInformacao;
    }

    public void setItemInformacao(Object itemInformacao) {
        this.itemInformacao = itemInformacao;
    }
}

