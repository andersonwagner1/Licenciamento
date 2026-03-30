package br.com.prefeitura.licenciamento.dto;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
public class InformacoesImovel {
    @JsonProperty("DadosImovel")
     @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    private List<DadosImovel> dadosImovel;

    public List<DadosImovel> getDadosImovel() {
        return dadosImovel;
    }

    public void setDadosImovel(List<DadosImovel> dadosImovel) {
        this.dadosImovel = dadosImovel;
    }

    

}

