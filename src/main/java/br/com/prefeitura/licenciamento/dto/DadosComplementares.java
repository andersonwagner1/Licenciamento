package br.com.prefeitura.licenciamento.dto;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true) // Ignora campos que sobrarem
@JsonInclude(JsonInclude.Include.NON_NULL)   // Ignora nulos
public class DadosComplementares {
    @JsonProperty("AreaPublicidades")
     @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    private List<AreaPublicidade> areaPublicidades;

   public List<AreaPublicidade> getAreaPublicidades() {
        return areaPublicidades;
    }

    public void setAreaPublicidades(List<AreaPublicidade> areaPublicidades) {
        this.areaPublicidades = areaPublicidades;
    }

   @JsonProperty("Horarios")
// Isso força o Jackson a aceitar tanto { "Horario": ... } quanto [{ "Horario": ... }]
@JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
private List<Object> horarios;


    public List<Object> getHorarios() {
        return horarios;
    }

    public void setHorarios(List<Object> horarios) {
        this.horarios = horarios;
    }
}

