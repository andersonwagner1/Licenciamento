package br.com.prefeitura.licenciamento.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AreaPublicidade {
     @JsonProperty("Area")
    private Double area;
    @JsonProperty("AreaPublicidade")
    private Object areaPublicidade;
    public Double getArea() {
        return area;
    }
    public void setArea(Double area) {
        this.area = area;
    }
    public Object getAreaPublicidade() {
        return areaPublicidade;
    }
    public void setAreaPublicidade(Object areaPublicidade) {
        this.areaPublicidade = areaPublicidade;
    }

    

    
    
}
