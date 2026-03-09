package br.com.prefeitura.licenciamento.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class DadosComplementaresDto {

    @JsonProperty("AreaPublicidades")
    private List<Object> areaPublicidades;  // vazio no JSON

    @JsonProperty("Horarios")
    private List<Object> horarios;  // vazio no JSON

	public List<Object> getAreaPublicidades() {
		return areaPublicidades;
	}

	public void setAreaPublicidades(List<Object> areaPublicidades) {
		this.areaPublicidades = areaPublicidades;
	}

	public List<Object> getHorarios() {
		return horarios;
	}

	public void setHorarios(List<Object> horarios) {
		this.horarios = horarios;
	}

    
}
