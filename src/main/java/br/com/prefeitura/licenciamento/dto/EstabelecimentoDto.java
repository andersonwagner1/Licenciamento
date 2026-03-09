package br.com.prefeitura.licenciamento.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class EstabelecimentoDto {

    @JsonProperty("Estabelecido")
    private Boolean estabelecido;

    @JsonProperty("EnderecosViabilidade")
    private List<EnderecoViabilidadeDto> enderecosViabilidade;

    @JsonProperty("InformacoesImovel")
    private List<InformacaoImovelDto> informacoesImovel;

    @JsonProperty("TipoUnidade")
    private TipoUnidadeDto tipoUnidade;

    @JsonProperty("FormasAtuacao")
    private List<FormaAtuacaoDto> formasAtuacao;

    @JsonProperty("Cnaes")
    private List<CnaeDto> cnaes;

    @JsonProperty("AtividadeAuxiliares")
    private List<AtividadeAuxiliarDto> atividadeAuxiliares;

    @JsonProperty("DadosComplementares")
    private DadosComplementaresDto dadosComplementares;

    // Getters e Setters

    public Boolean getEstabelecido() {
        return estabelecido;
    }

    public void setEstabelecido(Boolean estabelecido) {
        this.estabelecido = estabelecido;
    }

    public List<EnderecoViabilidadeDto> getEnderecosViabilidade() {
        return enderecosViabilidade;
    }

    public void setEnderecosViabilidade(List<EnderecoViabilidadeDto> enderecosViabilidade) {
        this.enderecosViabilidade = enderecosViabilidade;
    }

    public List<InformacaoImovelDto> getInformacoesImovel() {
        return informacoesImovel;
    }

    public void setInformacoesImovel(List<InformacaoImovelDto> informacoesImovel) {
        this.informacoesImovel = informacoesImovel;
    }

    public TipoUnidadeDto getTipoUnidade() {
        return tipoUnidade;
    }

    public void setTipoUnidade(TipoUnidadeDto tipoUnidade) {
        this.tipoUnidade = tipoUnidade;
    }

    public List<FormaAtuacaoDto> getFormasAtuacao() {
        return formasAtuacao;
    }

    public void setFormasAtuacao(List<FormaAtuacaoDto> formasAtuacao) {
        this.formasAtuacao = formasAtuacao;
    }

    public List<CnaeDto> getCnaes() {
        return cnaes;
    }

    public void setCnaes(List<CnaeDto> cnaes) {
        this.cnaes = cnaes;
    }

    public List<AtividadeAuxiliarDto> getAtividadeAuxiliares() {
        return atividadeAuxiliares;
    }

    public void setAtividadeAuxiliares(List<AtividadeAuxiliarDto> atividadeAuxiliares) {
        this.atividadeAuxiliares = atividadeAuxiliares;
    }

    public DadosComplementaresDto getDadosComplementares() {
        return dadosComplementares;
    }

    public void setDadosComplementares(DadosComplementaresDto dadosComplementares) {
        this.dadosComplementares = dadosComplementares;
    }
}
