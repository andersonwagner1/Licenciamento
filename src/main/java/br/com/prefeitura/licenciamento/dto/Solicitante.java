package br.com.prefeitura.licenciamento.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
public class Solicitante {
    @JsonProperty("Identificacao")
    private String identificacao;

    @JsonProperty("TipoIdentificacao")
    private String tipoIdentificacao;

    @JsonProperty("RG")
    private Rg rG;

    @JsonProperty("Nome")
    private String nome;

    @JsonProperty("EstadoCivil")
    private String estadoCivil;

    @JsonProperty("Nacionalidade")
    private String nacionalidade;

    @JsonProperty("Telefone")
    private String telefone;

    @JsonProperty("Email")
    private String email;

    @JsonProperty("Endereco")
    private Object endereco;

    @JsonProperty("CodigoTipoRaca")
    private Object codigoTipoRaca;

    public String getIdentificacao() {
        return identificacao;
    }

    public void setIdentificacao(String identificacao) {
        this.identificacao = identificacao;
    }

    public String getTipoIdentificacao() {
        return tipoIdentificacao;
    }

    public void setTipoIdentificacao(String tipoIdentificacao) {
        this.tipoIdentificacao = tipoIdentificacao;
    }

    public Rg getRG() {
        return rG;
    }

    public void setRG(Rg rG) {
        this.rG = rG;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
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

