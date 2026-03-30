package br.com.prefeitura.licenciamento.dto;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
@JsonIgnoreProperties(ignoreUnknown = true)
public class SituacoesSolicitacao {
    @JsonProperty("SituacaoSolicitacaoEntity")
    // ESSA LINHA É A CHAVE: Ela aceita tanto {} quanto [{}]
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    private List<SituacaoSolicitacaoEntity> situacaoSolicitacaoEntity;

    public List<SituacaoSolicitacaoEntity> getSituacaoSolicitacaoEntity() {
        return situacaoSolicitacaoEntity;
    }

    public void setSituacaoSolicitacaoEntity(List<SituacaoSolicitacaoEntity> situacaoSolicitacaoEntity) {
        this.situacaoSolicitacaoEntity = situacaoSolicitacaoEntity;
    }
}

