package br.com.prefeitura.licenciamento.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SolicitacaoLicencaDto {

    @JsonProperty("IdSolicitacaoLicenca")
    private Long idSolicitacaoLicenca;

    @JsonProperty("Solicitante")
    private SolicitanteDto solicitante;

    @JsonProperty("ProtocoloViabilidade")
    private String protocoloViabilidade;

    @JsonProperty("CNPJ")
    private String cnpj;

    @JsonProperty("SituacoesSolicitacao")
    private List<SituacaoSolicitacaoDto> situacoesSolicitacao;

    @JsonProperty("Estabelecimento")
    private EstabelecimentoDto estabelecimento;

    @JsonProperty("Licencas")
    private List<LicencaDto> licencas;

    @JsonProperty("Resultado")
    private ResultadoDto resultado;

    // Getters e Setters

    public Long getIdSolicitacaoLicenca() {
        return idSolicitacaoLicenca;
    }

    public void setIdSolicitacaoLicenca(Long idSolicitacaoLicenca) {
        this.idSolicitacaoLicenca = idSolicitacaoLicenca;
    }

    public SolicitanteDto getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(SolicitanteDto solicitante) {
        this.solicitante = solicitante;
    }

    public String getProtocoloViabilidade() {
        return protocoloViabilidade;
    }

    public void setProtocoloViabilidade(String protocoloViabilidade) {
        this.protocoloViabilidade = protocoloViabilidade;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public List<SituacaoSolicitacaoDto> getSituacoesSolicitacao() {
        return situacoesSolicitacao;
    }

    public void setSituacoesSolicitacao(List<SituacaoSolicitacaoDto> situacoesSolicitacao) {
        this.situacoesSolicitacao = situacoesSolicitacao;
    }

    public EstabelecimentoDto getEstabelecimento() {
        return estabelecimento;
    }

    public void setEstabelecimento(EstabelecimentoDto estabelecimento) {
        this.estabelecimento = estabelecimento;
    }

    public List<LicencaDto> getLicencas() {
        return licencas;
    }

    public void setLicencas(List<LicencaDto> licencas) {
        this.licencas = licencas;
    }

    public ResultadoDto getResultado() {
        return resultado;
    }

    public void setResultado(ResultadoDto resultado) {
        this.resultado = resultado;
    }
}
