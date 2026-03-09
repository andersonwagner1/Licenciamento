package br.com.prefeitura.licenciamento.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SolicitanteDto {

    @JsonProperty("Identificacao")
    private Long identificacao;

    @JsonProperty("TipoIdentificacao")
    private Integer tipoIdentificacao;

    @JsonProperty("RG")
    private RgDto rg;

    @JsonProperty("Nome")
    private String nome;

    @JsonProperty("EstadoCivil")
    private Integer estadoCivil;

    @JsonProperty("Nacionalidade")
    private String nacionalidade;

    @JsonProperty("Telefone")
    private Long telefone;

    @JsonProperty("Email")
    private String email;

    @JsonProperty("Endereco")
    private Object endereco; // null in JSON, use Object or create class if defined later

    @JsonProperty("CodigoTipoRaca")
    private Object codigoTipoRaca; // null in JSON

    // Getters e Setters

    public Long getIdentificacao() {
        return identificacao;
    }

    public void setIdentificacao(Long identificacao) {
        this.identificacao = identificacao;
    }

    public Integer getTipoIdentificacao() {
        return tipoIdentificacao;
    }

    public void setTipoIdentificacao(Integer tipoIdentificacao) {
        this.tipoIdentificacao = tipoIdentificacao;
    }

    public RgDto getRg() {
        return rg;
    }

    public void setRg(RgDto rg) {
        this.rg = rg;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(Integer estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public Long getTelefone() {
        return telefone;
    }

    public void setTelefone(Long telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Object getEndereco() {
        return endereco;
    }

    public void setEndereco(Object endereco) {
        this.endereco = endereco;
    }

    public Object getCodigoTipoRaca() {
        return codigoTipoRaca;
    }

    public void setCodigoTipoRaca(Object codigoTipoRaca) {
        this.codigoTipoRaca = codigoTipoRaca;
    }
}
