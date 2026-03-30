package br.com.prefeitura.licenciamento.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
public class Rg {
    @JsonProperty("Numero")
    private String numero;

    @JsonProperty("UF")
    private String uF;

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getUF() {
        return uF;
    }

    public void setUF(String uF) {
        this.uF = uF;
    }
}

