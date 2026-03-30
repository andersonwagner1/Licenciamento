package br.com.prefeitura.licenciamento.model;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;



/**
 * Classe de chave composta para JucespCnaeProcesso.
 */
@Embeddable
public class JucespCnaeProcessoId implements Serializable {
    
    private static final long serialVersionUID = 1L;

    @Column(name = "ID_SOLICITACAO", nullable = false, length = 50)
    private Integer idSolicitacao;

    @Column(name = "CD_CNAE", nullable = false, length = 20)
    private String cdCnae;

    public JucespCnaeProcessoId() {}

    public JucespCnaeProcessoId(Integer idSolicitacao, String cdCnae) {
        this.idSolicitacao = idSolicitacao;
        this.cdCnae = cdCnae;
    }

    
    

    public String getCdCnae() {
        return cdCnae;
    }

    public void setCdCnae(String cdCnae) {
        this.cdCnae = cdCnae;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof JucespCnaeProcessoId)) return false;
        JucespCnaeProcessoId that = (JucespCnaeProcessoId) o;
        return Objects.equals(idSolicitacao, that.idSolicitacao) &&
               Objects.equals(cdCnae, that.cdCnae);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idSolicitacao, cdCnae);
    }

    public static long getSerialversionuid() {
        return serialVersionUID;
    }

    public Integer getIdSolicitacao() {
        return idSolicitacao;
    }

    public void setIdSolicitacao(Integer idSolicitacao) {
        this.idSolicitacao = idSolicitacao;
    }
}
