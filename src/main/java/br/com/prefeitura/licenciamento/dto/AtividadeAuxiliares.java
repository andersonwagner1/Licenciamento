package br.com.prefeitura.licenciamento.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
public class AtividadeAuxiliares {
    @JsonProperty("AtividadeAuxiliar")
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    private List<AtividadeAuxiliar> atividadeAuxiliar;

    public List<AtividadeAuxiliar> getAtividadeAuxiliar() {
        return atividadeAuxiliar;
    }

    public void setAtividadeAuxiliar(List<AtividadeAuxiliar> atividadeAuxiliar) {
        this.atividadeAuxiliar = atividadeAuxiliar;
    }
}

