package br.com.prefeitura.licenciamento.service.ws;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import br.com.prefeitura.licenciamento.dto.DtoFiltro;
import br.com.prefeitura.licenciamento.main.ESituacao;
import br.com.prefeitura.licenciamento.model.JucepsLicenciamentoLog;

import br.com.prefeitura.licenciamento.model.ProtocoloLicenciamento;
import br.com.prefeitura.licenciamento.repository.EmpresaLicenciamentoRepository;
import br.com.prefeitura.licenciamento.repository.LicenciamentoLogRespository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import java.sql.Timestamp;



import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/**
 * Classe responsevale para realizar a busca e gravar os dados vindo da jucesp para o banco de dados da prefeitura
 */
@Service

public class ComunicaJucesp {

    @Autowired private EmpresaLicenciamentoRepository repository;
    @Autowired private LicenciamentoLogRespository repositoryLog;

    @Autowired private JucespSoapClient soapClient;
    @Autowired private JucespXmlParser xmlParser;

    /**
     * Realiza a pesquisa por Dia, iniciando pela data 15/10/2019 (pois é o primeiro registro que existe da prefeitura com a jucesp)
     * o metodo ira buscar a utlima data ja cadatrada pegar a data anterior e considerar a proxima carga
     * a consulta é feita por 1 dia de pesquisa e grava os logs de quantos registro existem antes de carregar para futura consulta
     */
     private void listarDatas(){
  
        Timestamp timestamp = repository.buscarDataMaxima();
    
    // Se o banco estiver vazio, define uma data padrão (ex: hoje)
        LocalDate ultimaData = (timestamp == null) ? LocalDate.of(2019, 10, 15) :  timestamp.toLocalDateTime().toLocalDate() ; // data inicial do processo jucesp


        ultimaData = ultimaData.plusDays(-1); ///pegue a data anterior
       
        LocalDate hoje = LocalDate.now(); //data de hoje

        while (!ultimaData.isAfter(hoje)) {
            realizarPesquisaPelaData(ultimaData);
            ultimaData = ultimaData.plusDays(1); // Incrementa um dia
         }
    }   

    /**
     * Realiza a data do dia selecionado, o metodo grava o lgo de quanto registro existem e realiza a a lista de busca detalhada
     * @param dataConsulta
     */
    private void realizarPesquisaPelaData(LocalDate dataConsulta){
        String dataStr = dataConsulta.format(DateTimeFormatter.ISO_LOCAL_DATE);

        
        Date dateFiltro = Date.from(dataConsulta.atStartOfDay(ZoneId.systemDefault()).toInstant());

        // 1. Busca lista de IDs
        String xmlLista = soapClient.callSoapAction("ListarSolicitacoesPorData", soapClient.buildListarProtocolosXml(dataStr));
        List<Long> listaIds = xmlParser.extrairProtocolos(xmlLista);


        //registrar no log
        JucepsLicenciamentoLog l = new JucepsLicenciamentoLog();
        l.setDsSituacao("Total de Registro: " + listaIds.size());
        l.setId(dateFiltro);
        repositoryLog.save(l);


        /**
         * Realiza a busca detalhada de todos os registro encontrado
         */
        for (Long id : listaIds) {
            // verifica se o registro ja não foi pesquisado
            Optional<ProtocoloLicenciamento> existe = repository.findById(id.intValue());
            
            // 2. Busca detalhes da solicitação
            String xmlDetalhe = soapClient.callSoapAction("ConsultarSolicitacaoLicenciamento", soapClient.buildConsultarSolicitacaoXml(id));
            ProtocoloLicenciamento resultado = xmlParser.parseDetalhes(xmlDetalhe);

            /**
             * Se não não retornou nada no sistema o sistema ira realizar uma nova busca
             */
            if (resultado == null) continue;

            //caso não eixsta o registro no banco de dados da prefeitura realizar a busca detalhada na jucesp
            if (existe.isEmpty()) {
                // 3. Busca Razão Social se for novo
                String xmlEmpresa = soapClient.callSoapAction("ConsultarDadosEmpresa", soapClient.buildConsultarDadosEmpresaXml(resultado.getNrProtocolo()));
                resultado.setDsRazaoSocial(xmlParser.extrairRazaoSocial(xmlEmpresa));
                resultado.setDtFiltro(dateFiltro);
                resultado.setDtRegistrado(new Date());
                resultado.setIcSituacao(ESituacao.AGUARDAR);
                repository.save(resultado);
            } else {
                //Não realizada nada...
                ProtocoloLicenciamento p = existe.get();
                p.setJson(resultado.getJson());
                p.setDtFiltro(dateFiltro);
                repository.save(p);
            }
        }        
    }



    /** Inicia a pesquisa */
    public void executar() {
        listarDatas();
    }


    /**
     * Realiza a pesquisa manual por data inicial e data final, o sistema ira consutlar a jusceps para realizar a carga.
     * @param dtoFiltro
     */
    public void executarManual(DtoFiltro dtoFiltro){
        
    
    // Se o banco estiver vazio, define uma data padrão (ex: hoje)
        Date dataInicial = dtoFiltro.getDtInicial();
        Date dataFinal = dtoFiltro.getDtFinal();

        LocalDate localDataInicial = dataInicial.toInstant()
                                       .atZone(ZoneId.systemDefault())
                                       .toLocalDate();
        LocalDate localDatafinal = dataFinal.toInstant()
                                       .atZone(ZoneId.systemDefault())
                                       .toLocalDate();


        localDataInicial = localDataInicial.plusDays(-1); ///pegue a data anterior
        localDatafinal = localDatafinal.plusDays(1); ///pegue a data anterior
       
        

        while (!localDataInicial.isAfter(localDatafinal)) {
            realizarPesquisaPelaData(localDataInicial);
            localDataInicial = localDataInicial.plusDays(1); // Incrementa um dia
         }
    }
    
}
