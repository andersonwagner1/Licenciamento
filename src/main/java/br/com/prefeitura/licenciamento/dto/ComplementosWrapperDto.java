package br.com.prefeitura.licenciamento.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ComplementosWrapperDto {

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