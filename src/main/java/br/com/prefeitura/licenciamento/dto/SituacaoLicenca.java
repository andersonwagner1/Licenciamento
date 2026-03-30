package br.com.prefeitura.licenciamento.dto;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
public class SituacaoLicenca {
    @JsonProperty("SituacaoLicencaEntity")
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    private List<SituacaoLicencaEntity> situacaoLicencaEntity;

    public List<SituacaoLicencaEntity> getSituacaoLicencaEntity() {
        return situacaoLicencaEntity;
    }

    public void setSituacaoLicencaEntity(List<SituacaoLicencaEntity> situacaoLicencaEntity) {
        this.situacaoLicencaEntity = situacaoLicencaEntity;
    }
}

