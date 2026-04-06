package br.com.prefeitura.licenciamento.dao;

import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import br.com.prefeitura.licenciamento.main.ESituacao;
import br.com.prefeitura.licenciamento.model.Cnae;
import br.com.prefeitura.licenciamento.model.JucespCnaeProcesso;
import br.com.prefeitura.licenciamento.model.ProtocoloLicenciamento;
@Deprecated
public class GravarBanco {
	private Session session = null;
	private SessionFactory sessionFactory;

	public GravarBanco() {
		sessionFactory = new Configuration().configure().buildSessionFactory();
		session = sessionFactory.openSession();

	}

	public void inicar() {

	}

	public void fechar() {

		session.close();
		sessionFactory.close();
	}
	
	
	public ProtocoloLicenciamento consultarPorId(String id) {
	    try {
	        return session.get(ProtocoloLicenciamento.class, id);
	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    }
	}

	public void atualizarDadosEmpresa(List<JucespCnaeProcesso> cnaeJucesp) {
		Transaction tx = null;

		try {
			tx = session.beginTransaction(); // Inicia a transação

			for(JucespCnaeProcesso protocolo : cnaeJucesp){				
				
				session.merge(protocolo);
			}
			tx.commit(); // Comita se deu tudo certo
		} catch (Exception e) {
			if (tx != null)
				tx.rollback(); // Reverte se deu erro
			e.printStackTrace();
		} finally {
			// session.close();
		}
		
	}
	
	
	
	public void executar(List<ProtocoloLicenciamento> protocolos){
		Transaction tx = null;

		try {
			tx = session.beginTransaction(); // Inicia a transação

			for(ProtocoloLicenciamento protocolo : protocolos){
				session.merge(protocolo);				
			}

			tx.commit(); // Comita se deu tudo certo
		} catch (Exception e) {
			if (tx != null)
				tx.rollback(); // Reverte se deu erro
			e.printStackTrace();
		} finally {
			// session.close();
		}
		
		
		
	}
	
	
	public void executar(String[] protocolos, Date dtFiltro){
		Transaction tx = null;

		try {
			tx = session.beginTransaction(); // Inicia a transação

			for(String protocolo : protocolos){
				
				ProtocoloLicenciamento existente = consultarPorId(protocolo);
				
				//MIGRAR APENAS PROTOCOLOS NOVOS
				if(existente == null){
					ProtocoloLicenciamento p = new ProtocoloLicenciamento();
					p.setNrProtocolo(protocolo);
					p.setIcSituacao(ESituacao.LIBERADO_PARA_PREFEITURA);
					p.setDsObservacao("protocolos liberado da prefeitura aguardando dados da empresa ");
					p.setDtFiltro(dtFiltro);
					p.setDtRegistrado(new Date());
					session.merge(p);
				}
			}

			tx.commit(); // Comita se deu tudo certo
		} catch (Exception e) {
			if (tx != null)
				tx.rollback(); // Reverte se deu erro
			e.printStackTrace();
		} finally {
			// session.close();
		}
		
		
		
	}
	
	public void salva(Cnae cnae) {
		Transaction tx = null;

		try {
			tx = session.beginTransaction(); // Inicia a transação

			// Sua lógica de persistência aqui
			session.merge(cnae);

			tx.commit(); // Comita se deu tudo certo
		} catch (Exception e) {
			if (tx != null)
				tx.rollback(); // Reverte se deu erro
			e.printStackTrace();
		} finally {
			// session.close();
		}
		
	}

	
	public void salva(ProtocoloLicenciamento protocoloLicenciamento) {
		Transaction tx = null;

		try {
			tx = session.beginTransaction(); // Inicia a transação

			// Sua lógica de persistência aqui
			session.merge(protocoloLicenciamento);

			tx.commit(); // Comita se deu tudo certo
		} catch (Exception e) {
			if (tx != null)
				tx.rollback(); // Reverte se deu erro
			e.printStackTrace();
		} finally {
			// session.close();
		}
		
	}

	
	
	public void executar(ProtocoloLicenciamento p) {
		Transaction tx = null;

		try {
			tx = session.beginTransaction(); // Inicia a transação

			// Sua lógica de persistência aqui
			session.merge(p);

			tx.commit(); // Comita se deu tudo certo
		} catch (Exception e) {
			if (tx != null)
				tx.rollback(); // Reverte se deu erro
			e.printStackTrace();
		} finally {
			// session.close();
		}
		// session.getTransaction().commit();
	}
	

	/**
	 * Verifica se houve alguma outra solicitação com o mesmo cnae e cnpj com menos de 2 anos de abertura
	 * @param cdCnae
	 * @param cnpj
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public List<JucespCnaeProcesso> verificarSeHouveAlgumaOutraSolicitacaoComMesmoCnae(String cdCnae, String cnpj, Integer idSolicitacao) {
		 try {
		        
			//Antigamente era 2 anos, agora mudou para 6 meses
			 String sql = "SELECT C.* " +
                     "FROM JUCESP_PROCESSO_CNAE C " +
                     "INNER JOIN JUCESP_LICENCIAMENTO L " +
                     "ON L.ID_SOLICITACAO = C.DS_PROTOCOLO_JUCESP " +
                     "WHERE ID_SOLICITACAO < :IDsolicitacao " + // essa verificação indica se houve outras solicitaç~eos abaixo com mesmo cnpj e cnae 
                     "AND C.CD_CNAE = :cdCnae " +
                     "AND L.NR_CNPJ = :nrCnpj" + 
                     " AND (c.DT_ABERTURA >= ADD_MONTHS(SYSDATE, - 6) OR C.DT_ABERTURA IS NULL) ORDER BY L.ID_SOLICITACAO ASC";
			 
			 
			/* String sql = " SELECT l.*	FROM JUCESP_LICENCIAMENTO L " + 
		        			" INNER JOIN  JUCESP_PROCESSO_CNAE PC "  +
		        	        " ON PC.DS_PROTOCOLO_JUCESP = L.ID_SOLICITACAO " +
		        	        " WHERE ID_SOLICITACAO < :IDsolicitacao " + // essa verificação indica se houve outras solicitaç~eos abaixo com mesmo cnpj e cnae E GARANTE QUANDO TEM CARGA MUITO ALTO (PRIMEIRA CARGA)
		        	        " AND  PC.CD_CNAE = :cdCnae " +
		        	        " AND L.NR_CNPJ = :nrCnpj " +
		        	        " AND (PC.DT_ABERTURA >= ADD_MONTHS(SYSDATE, -24) OR PC.DT_ABERTURA IS NULL)"; //dois anos
*/
		        return session.createNativeQuery(sql, JucespCnaeProcesso.class)
		                      //.addEntity(JucespCnaeProcesso.class) // mapeia para a entidade
		                      .setParameter("cdCnae", cdCnae)
		                      .setParameter("nrCnpj", cnpj)
		                      .setParameter("IDsolicitacao", idSolicitacao)
		                      .list();
		    } catch (Exception e) {
		        e.printStackTrace();
		        return null;
		    }
	}
	
	
	@SuppressWarnings("unchecked")
	public List<JucespCnaeProcesso> verificarSeHouveRegistroCnaeSolicitado(String cdCnae, String cnpj, Integer idSolicitacao) {
		
		 try {
		        String sql = "SELECT C.* " +
		                     "FROM JUCESP_PROCESSO_CNAE C " +
		                     "INNER JOIN JUCESP_LICENCIAMENTO L " +
		                     "ON L.ID_SOLICITACAO = C.DS_PROTOCOLO_JUCESP " +
		                     "WHERE ID_SOLICITACAO < :IDsolicitacao " + // essa verificação indica se houve outras solicitaç~eos abaixo com mesmo cnpj e cnae 
		                     "AND C.CD_CNAE = :cdCnae " +
		                     "AND L.NR_CNPJ = :nrCnpj";

		        return session.createNativeQuery(sql, JucespCnaeProcesso.class)
		                      //.addEntity(JucespCnaeProcesso.class) // mapeia para a entidade
		                      .setParameter("cdCnae", cdCnae)
		                      .setParameter("nrCnpj", cnpj)
		                      .setParameter("IDsolicitacao", idSolicitacao)
		                      .list();
		    } catch (Exception e) {
		        e.printStackTrace();
		        return null;
		    }
		
	}
	

	
	
	/**
	 * Ela chama apenas os processo que estão com dsNumeroProcesso esta nulo
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public List<JucespCnaeProcesso> listarCnaesAguardandoParaCarregar() {
	    try {
	        return session.createQuery("FROM JucespCnaeProcesso WHERE dsNumeroProcesso is null  ORDER BY id.dsProtocoloJucesp ASC").list();
	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    }
		
	}
	
	@SuppressWarnings("unchecked")
	public List<String> listarInterresadosPeloCnaesAltoRiscoSemRepeticao() {
	    try {
	        // Busca apenas o nrProtocolo distinto
	        return session.createQuery(
	                "SELECT DISTINCT j.id.dsProtocoloJucesp " +
	                "FROM JucespCnaeProcesso j " +
	                "WHERE j.dsNumeroProcesso IS NULL")
	            .list();
	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    }
	}
	
	public ProtocoloLicenciamento consultaSolicitacaoPorSituacao(Integer idSolicitacao) {
		try {
	        @SuppressWarnings("unchecked")
			List<ProtocoloLicenciamento> t = session.createQuery("FROM ProtocoloLicenciamento WHERE id = :status")
	                      .setParameter("status", idSolicitacao)
	                     .list();
	        return t.get(0);
	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    }
		
	}

	public Cnae consultarCnaePorId(String cdCnae) {
		try {
	        @SuppressWarnings("unchecked")
			List<Cnae> t = session.createQuery("FROM Cnae WHERE cdCnae = :status")
	                      .setParameter("status", cdCnae)
	                     .list();
	        
	        if(t.size() == 0){
	        	return null;
	        }
	        
	        return t.get(0);
	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    }
			
	}


	

	
	
	
}
	


	
