package br.com.prefeitura.licenciamento.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class AreaPublicidades {
     @JsonProperty("Complemento") // Verifique se no JSON o item interno chama "Complemento" ou "ComplementoEntity"
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    private List<ComplementoDto> complemento;

    public List<ComplementoDto> getComplemento() {
        return complemento;
    }

    public void setComplemento(List<ComplementoDto> complemento) {
        this.complemento = complemento;
    }
    
}
