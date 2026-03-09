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

    @Column(name = "DS_PROTOCOLO_JUCESP", nullable = false, length = 50)
    private String dsProtocoloJucesp;

    @Column(name = "CD_CNAE", nullable = false, length = 20)
    private String cdCnae;

    public JucespCnaeProcessoId() {}

    public JucespCnaeProcessoId(String dsProtocoloJucesp, String cdCnae) {
        this.dsProtocoloJucesp = dsProtocoloJucesp;
        this.cdCnae = cdCnae;
    }

    public String getDsProtocoloJucesp() {
        return dsProtocoloJucesp;
    }

    public void setDsProtocoloJucesp(String dsProtocoloJucesp) {
        this.dsProtocoloJucesp = dsProtocoloJucesp;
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
        return Objects.equals(dsProtocoloJucesp, that.dsProtocoloJucesp) &&
               Objects.equals(cdCnae, that.cdCnae);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dsProtocoloJucesp, cdCnae);
    }
}
