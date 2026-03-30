package br.com.prefeitura.licenciamento.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
public class DadosImovel {
    @JsonProperty("AreaImovel")
    private String areaImovel;

    @JsonProperty("AreaEstabelecimento")
    private String areaEstabelecimento;

    @JsonProperty("AreaTerreno")
    private Object areaTerreno;

    @JsonProperty("ComprimentoTestada")
    private Object comprimentoTestada;

    @JsonProperty("NumeroFuncionario")
    private Object numeroFuncionario;

    @JsonProperty("ResponsavelInformacao")
    private ResponsavelInformacao responsavelInformacao;

    public String getAreaImovel() {
        return areaImovel;
    }

    public void setAreaImovel(String areaImovel) {
        this.areaImovel = areaImovel;
    }

    public String getAreaEstabelecimento() {
        return areaEstabelecimento;
    }

    public void setAreaEstabelecimento(String areaEstabelecimento) {
        this.areaEstabelecimento = areaEstabelecimento;
    }

    public Object getAreaTerreno() {
        return areaTerreno;
    }

    public void setAreaTerreno(Object areaTerreno) {
        this.areaTerreno = areaTerreno;
    }

    public Object getComprimentoTestada() {
        return comprimentoTestada;
    }

    public void setComprimentoTestada(Object comprimentoTestada) {
        this.comprimentoTestada = comprimentoTestada;
    }

    public Object getNumeroFuncionario() {
        return numeroFuncionario;
    }

    public void setNumeroFuncionario(Object numeroFuncionario) {
        this.numeroFuncionario = numeroFuncionario;
    }

    public ResponsavelInformacao getResponsavelInformacao() {
        return responsavelInformacao;
    }

    public void setResponsavelInformacao(ResponsavelInformacao responsavelInformacao) {
        this.responsavelInformacao = responsavelInformacao;
    }
}

