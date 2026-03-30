package br.com.prefeitura.licenciamento.dto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SolicitacaoLicencaDTO {
    @JsonProperty("IdSolicitacaoLicenca")
    private String idSolicitacaoLicenca;

    @JsonProperty("Solicitante")
    private Solicitante solicitante;

    @JsonProperty("ProtocoloViabilidade")
    private String protocoloViabilidade;

    @JsonProperty("CNPJ")
    private String cNPJ;

    @JsonProperty("SituacoesSolicitacao")
    private SituacoesSolicitacao situacoesSolicitacao;

    @JsonProperty("Estabelecimento")
    private Estabelecimento estabelecimento;

    @JsonProperty("Licencas")
    private Licencas licencas;

    @JsonProperty("Resultado")
    private Resultado resultado;

    public String getIdSolicitacaoLicenca() {
        return idSolicitacaoLicenca;
    }

    public void setIdSolicitacaoLicenca(String idSolicitacaoLicenca) {
        this.idSolicitacaoLicenca = idSolicitacaoLicenca;
    }

    public Solicitante getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(Solicitante solicitante) {
        this.solicitante = solicitante;
    }

    public String getProtocoloViabilidade() {
        return protocoloViabilidade;
    }

    public void setProtocoloViabilidade(String protocoloViabilidade) {
        this.protocoloViabilidade = protocoloViabilidade;
    }

    public String getCNPJ() {
        return cNPJ;
    }

    public void setCNPJ(String cNPJ) {
        this.cNPJ = cNPJ;
    }

    public SituacoesSolicitacao getSituacoesSolicitacao() {
        return situacoesSolicitacao;
    }

    public void setSituacoesSolicitacao(SituacoesSolicitacao situacoesSolicitacao) {
        this.situacoesSolicitacao = situacoesSolicitacao;
    }

    public Estabelecimento getEstabelecimento() {
        return estabelecimento;
    }

    public void setEstabelecimento(Estabelecimento estabelecimento) {
        this.estabelecimento = estabelecimento;
    }

    public Licencas getLicencas() {
        return licencas;
    }

    public void setLicencas(Licencas licencas) {
        this.licencas = licencas;
    }

    public Resultado getResultado() {
        return resultado;
    }

    public void setResultado(Resultado resultado) {
        this.resultado = resultado;
    }
}

