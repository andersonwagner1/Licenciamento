package br.com.prefeitura.licenciamento.model;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import br.com.prefeitura.licenciamento.main.ETipoAcao;

/**
 * Vinculo de CNAE com processo eletrônico aberto para a vigilância.
 */
@Entity
@Table(name = "JUCESP_LICENCIAMENTO_CNAE")
public class JucespCnaeProcesso {

    @EmbeddedId
    private JucespCnaeProcessoId id;

    @Column(name = "DS_NUMERO_PROCESSO", length = 50)
    private String dsNumeroProcesso;
    
    @Column(name = "DT_ABERTURA")
    private Date dtAbertura;
    
    @Column(name = "IC_ACAO", length = 50)
    @Enumerated(EnumType.STRING)
    private ETipoAcao icTipoAcao;


     
    
    
    

    public JucespCnaeProcesso() {}

    public JucespCnaeProcesso(JucespCnaeProcessoId id, String dsNumeroProcesso, ETipoAcao icTipoAcao) {
        this.id = id;
        this.dsNumeroProcesso = dsNumeroProcesso;
        this.icTipoAcao = icTipoAcao;
        
    }

    public JucespCnaeProcessoId getId() {
        return id;
    }

    public void setId(JucespCnaeProcessoId id) {
        this.id = id;
    }



	public ETipoAcao getIcTipoAcao() {
		return icTipoAcao;
	}

	public void setIcTipoAcao(ETipoAcao icTipoAcao) {
		this.icTipoAcao = icTipoAcao;
	}

	public Date getDtAbertura() {
		return dtAbertura;
	}

	public void setDtAbertura(Date dtAbertura) {
		this.dtAbertura = dtAbertura;
	}

    public String getDsNumeroProcesso() {
        return dsNumeroProcesso;
    }

    public void setDsNumeroProcesso(String dsNumeroProcesso) {
        this.dsNumeroProcesso = dsNumeroProcesso;
    }

   
	
	
    
    
}
