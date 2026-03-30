package br.com.prefeitura.licenciamento.dto;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
public class Licencas {
    @JsonProperty("LicencaEntity")
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    private List<LicencaEntity> licencaEntity;

    public List<LicencaEntity> getLicencaEntity() {
        return licencaEntity;
    }

    public void setLicencaEntity(List<LicencaEntity> licencaEntity) {
        this.licencaEntity = licencaEntity;
    }
}

