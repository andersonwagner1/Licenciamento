package br.com.prefeitura.licenciamento.dto;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
public class EnderecosViabilidade {
    @JsonProperty("EnderecoViabilidade")
       @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    private List<EnderecoViabilidade> enderecoViabilidade;

    public List<EnderecoViabilidade> getEnderecoViabilidade() {
        return enderecoViabilidade;
    }

    public void setEnderecoViabilidade(List<EnderecoViabilidade> enderecoViabilidade) {
        this.enderecoViabilidade = enderecoViabilidade;
    }

}

