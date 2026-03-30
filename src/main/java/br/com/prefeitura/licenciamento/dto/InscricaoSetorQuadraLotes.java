package br.com.prefeitura.licenciamento.dto;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
public class InscricaoSetorQuadraLotes {
    @JsonProperty("InscricaoImovel")
@JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
private List<InscricaoImovel> inscricaoImovel;

    public List<InscricaoImovel> getInscricaoImovel() {
        return inscricaoImovel;
    }

    public void setInscricaoImovel(List<InscricaoImovel> inscricaoImovel) {
        this.inscricaoImovel = inscricaoImovel;
    }
    

}

