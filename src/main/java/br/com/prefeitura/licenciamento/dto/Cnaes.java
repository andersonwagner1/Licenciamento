package br.com.prefeitura.licenciamento.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Cnaes {
    @JsonProperty("Cnae")
     @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    private List<Cnae> cnae;

    public List<Cnae> getCnae() {
        return cnae;
    }

    public void setCnae(List<Cnae> cnae) {
        this.cnae = cnae;
    }
}

