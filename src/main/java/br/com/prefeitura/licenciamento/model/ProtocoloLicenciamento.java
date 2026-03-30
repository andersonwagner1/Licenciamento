package br.com.prefeitura.licenciamento.model;

import java.util.Date;

import br.com.prefeitura.licenciamento.main.ESituacao;
import br.com.prefeitura.licenciamento.main.ETipoAcao;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;


@Entity
@Table(name="JUCESP_NOVA_LICENCIAMENTO")
public class ProtocoloLicenciamento {

	@Id
	@Column(name = "id_solicitacao") 
	private Integer id;


	@Column(name = "nr_Protocolo") 
	private String nrProtocolo;
	
	@Column(name = "nr_Cnpj") 
	private String nrCnpj;
	
	@Column(name = "ds_Razao_Social") 
	private String dsRazaoSocial;
	
	@Column(name = "ic_Acao")
	@Enumerated(EnumType.STRING)
	private ETipoAcao icAcao; //NOVA - ALTERAÇÃO - NÃO VERIFICADO
	
	@Column(name = "nr_Inscricao") 
	private Long nrInscricao;
	@Column(name = "ic_Situacao") 
	@Enumerated(EnumType.STRING)
	private ESituacao icSituacao; // AGUARDAR
	
	@Lob
	@Column(name = "ds_Observacao") 
	private String dsObservacao;
	@Column(name = "dt_Registrado") 
	private Date dtRegistrado;
	@Column(name = "dt_Filtro") 
	private Date dtFiltro;
	
	@Lob
	@Column(name = "json") 
	private String json;
	
	
	
	public ProtocoloLicenciamento(){
		this.icAcao = ETipoAcao.VERIFICAR_ACAO;
		this.dtRegistrado = new Date();
	}

	public String getNrProtocolo() {
		return nrProtocolo;
	}

	public void setNrProtocolo(String nrProtocolo) {
		this.nrProtocolo = nrProtocolo;
	}

	public String getNrCnpj() {
		return nrCnpj;
	}

	public void setNrCnpj(String nrCnpj) {
		this.nrCnpj = nrCnpj;
	}

	public Long getNrInscricao() {
		return nrInscricao;
	}

	public void setNrInscricao(Long nrInscricao) {
		this.nrInscricao = nrInscricao;
	}

	public ESituacao getIcSituacao() {
		return icSituacao;
	}

	public void setIcSituacao(ESituacao icSituacao) {
		this.icSituacao = icSituacao;
	}

	public String getDsObservacao() {
		return dsObservacao;
	}

	public void setDsObservacao(String dsObservacao) {
		this.dsObservacao = dsObservacao;
	}

	public Date getDtRegistrado() {
		return dtRegistrado;
	}

	public void setDtRegistrado(Date dtRegistrado) {
		this.dtRegistrado = dtRegistrado;
	}

	public Date getDtFiltro() {
		return dtFiltro;
	}

	public void setDtFiltro(Date dtFiltro) {
		this.dtFiltro = dtFiltro;
	}

	public String getJson() {
		return json;
	}

	public void setJson(String json) {
		this.json = json;
	}

	public ETipoAcao getIcAcao() {
		return icAcao;
	}

	public void setIcAcao(ETipoAcao icAcao) {
		this.icAcao = icAcao;
	}

	public String getDsRazaoSocial() {
		return dsRazaoSocial;
	}

	public void setDsRazaoSocial(String dsRazaoSocial) {
		this.dsRazaoSocial = dsRazaoSocial;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}


}


