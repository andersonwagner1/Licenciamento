package br.com.prefeitura.licenciamento.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
public class Estabelecimento {
    @JsonProperty("Estabelecido")
    private String estabelecido;

    @JsonProperty("EnderecosViabilidade")
    private EnderecosViabilidade enderecosViabilidade;

    @JsonProperty("InformacoesImovel")
    private InformacoesImovel informacoesImovel;

    @JsonProperty("TipoUnidade")
    private TipoUnidade tipoUnidade;

    @JsonProperty("FormasAtuacao")
    private FormasAtuacao formasAtuacao;

    @JsonProperty("Cnaes")
    private Cnaes cnaes;

    @JsonProperty("AtividadeAuxiliares")
    private AtividadeAuxiliares atividadeAuxiliares;

    @JsonProperty("DadosComplementares")
    private DadosComplementares dadosComplementares;

    public String getEstabelecido() {
        return estabelecido;
    }

    public void setEstabelecido(String estabelecido) {
        this.estabelecido = estabelecido;
    }

    public EnderecosViabilidade getEnderecosViabilidade() {
        return enderecosViabilidade;
    }

    public void setEnderecosViabilidade(EnderecosViabilidade enderecosViabilidade) {
        this.enderecosViabilidade = enderecosViabilidade;
    }

    public InformacoesImovel getInformacoesImovel() {
        return informacoesImovel;
    }

    public void setInformacoesImovel(InformacoesImovel informacoesImovel) {
        this.informacoesImovel = informacoesImovel;
    }

    public TipoUnidade getTipoUnidade() {
        return tipoUnidade;
    }

    public void setTipoUnidade(TipoUnidade tipoUnidade) {
        this.tipoUnidade = tipoUnidade;
    }

    public FormasAtuacao getFormasAtuacao() {
        return formasAtuacao;
    }

    public void setFormasAtuacao(FormasAtuacao formasAtuacao) {
        this.formasAtuacao = formasAtuacao;
    }

    public Cnaes getCnaes() {
        return cnaes;
    }

    public void setCnaes(Cnaes cnaes) {
        this.cnaes = cnaes;
    }

    public AtividadeAuxiliares getAtividadeAuxiliares() {
        return atividadeAuxiliares;
    }

    public void setAtividadeAuxiliares(AtividadeAuxiliares atividadeAuxiliares) {
        this.atividadeAuxiliares = atividadeAuxiliares;
    }

    public DadosComplementares getDadosComplementares() {
        return dadosComplementares;
    }

    public void setDadosComplementares(DadosComplementares dadosComplementares) {
        this.dadosComplementares = dadosComplementares;
    }
}

