package br.com.prefeitura.licenciamento.dto;

import java.util.ArrayList;
import java.util.List;

public class DtoLicenciamento {

	private String numeroProtocolo;
	private String razaoSocial;
	private Long idSolicitacaoLicenca;
	private String icSituacao;

	private List<LicencaEntity> vigilancia;

	private List<LicencaEntity> meioAmbiente;

	private SolicitacaoLicencaDTO dto;

	private List<DtoProcessoCnae> listaCnaes;
	
	
	public DtoLicenciamento(){
		vigilancia = new ArrayList<LicencaEntity>();
		LicencaEntity e = new LicencaEntity();
		e.setNumeroProtocolo("ESTES");
		vigilancia.add(e);
		addCnaes("tESTE");
	}

	public String getNumeroProtocolo() {
		return numeroProtocolo;
	}

	public void setNumeroProtocolo(String numeroProtocolo) {
		
		this.numeroProtocolo = numeroProtocolo;
	}

	public SolicitacaoLicencaDTO getDto() {
		return dto;
	}

	public void setDto(SolicitacaoLicencaDTO dto) {
		this.dto = dto;
	}

	public List<LicencaEntity> getMeioAmbiente() {
		return meioAmbiente;
	}

	public void setMeioAmbiente(List<LicencaEntity> meioAmbiente) {
		this.meioAmbiente = meioAmbiente;
	}

	public List<LicencaEntity> getVigilancia() {
		return vigilancia;
	}

	public void setVigilancia(List<LicencaEntity> vigilancia) {
		this.vigilancia = vigilancia;
	}

	public String getRazaoSocial() {
		return razaoSocial;
	}

	public void setRazaoSocial(String razaoSocial) {
		this.razaoSocial = razaoSocial;
	}

	public Long getIdSolicitacaoLicenca() {
		return idSolicitacaoLicenca;
	}

	public void setIdSolicitacaoLicenca(Long idSolicitacaoLicenca) {
		this.idSolicitacaoLicenca = idSolicitacaoLicenca;
	}

	public List<DtoProcessoCnae> getListaCnaes() {
		return listaCnaes;
	}

	public void setListaCnaes(List<DtoProcessoCnae> listaCnaes) {
		this.listaCnaes = listaCnaes;
	}

	public void addCnaes(String string) {
		this.listaCnaes = new ArrayList<DtoProcessoCnae>();
		DtoProcessoCnae e = new DtoProcessoCnae();
		e.setCdCnae("123");
		e.setDsCnae("CNAES DESCONHECIDO");
		listaCnaes.add(e);
		
	}

	public String getIcSituacao() {
		return icSituacao;
	}

	public void setIcSituacao(String icSituacao) {
		this.icSituacao = icSituacao;
	}
	
	
	

	// getters e setters
}