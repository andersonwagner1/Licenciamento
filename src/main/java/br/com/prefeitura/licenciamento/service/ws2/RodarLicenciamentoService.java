package br.com.prefeitura.licenciamento.service.ws2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import br.com.prefeitura.licenciamento.model.ProtocoloLicenciamento;
import br.com.prefeitura.licenciamento.repository.EmpresaLicenciamentoRepository;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import org.springframework.context.ApplicationContext;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.sql.Timestamp;



import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Service
public class RodarLicenciamentoService {

    @Autowired private EmpresaLicenciamentoRepository repository;
    @Autowired private JucespSoapClient soapClient;
    @Autowired private JucespXmlParser xmlParser;

    private boolean executando = false;

    //@Scheduled(cron = "*/30 * * * * *")
    public void executarAgendado() {
        if (executando) return;
        try {
            executando = true;
            run();
        } finally {
            executando = false;
        }
    }


     public static void main(String[] args) {

        ApplicationContext context =  SpringApplication.run(br.com.prefeitura.licenciamento.LicenciamentoApplication.class, args);
        RodarLicenciamentoService agendamento = context.getBean(RodarLicenciamentoService.class);

        // Executa manualmente
        agendamento.executarAgendado();

        System.out.println("✅ Execução manual finalizada");
    }

    /**
     * Iniciar a execução do sistema
     */
    public void run() {

        listarDatas();
       //  LocalDate dataConsulta = LocalDate.of(2022, 10, 24);

        //Caso queira que rode manualmente

        //Inicialização da busca por data
       
    }

    private void realizarPesquisaPelaData(LocalDate dataConsulta){
        String dataStr = dataConsulta.format(DateTimeFormatter.ISO_LOCAL_DATE);
        Date dateFiltro = Date.from(dataConsulta.atStartOfDay(ZoneId.systemDefault()).toInstant());

        // 1. Busca lista de IDs
        String xmlLista = soapClient.callSoapAction("ListarSolicitacoesPorData", soapClient.buildListarProtocolosXml(dataStr));
        List<Long> listaIds = xmlParser.extrairProtocolos(xmlLista);

        for (Long id : listaIds) {
            Optional<ProtocoloLicenciamento> existe = repository.findById(id.intValue());
            
            // 2. Busca detalhes da solicitação
            String xmlDetalhe = soapClient.callSoapAction("ConsultarSolicitacaoLicenciamento", soapClient.buildConsultarSolicitacaoXml(id));
            ProtocoloLicenciamento resultado = xmlParser.parseDetalhes(xmlDetalhe);

            if (resultado == null) continue;

            if (existe.isEmpty()) {
                // 3. Busca Razão Social se for novo
                String xmlEmpresa = soapClient.callSoapAction("ConsultarDadosEmpresa", soapClient.buildConsultarDadosEmpresaXml(resultado.getNrProtocolo()));
                resultado.setDsRazaoSocial(xmlParser.extrairRazaoSocial(xmlEmpresa));
                resultado.setDtFiltro(dateFiltro);
                resultado.setDtRegistrado(new Date());
                resultado.setIcSituacao("AGUARDAR");
                repository.save(resultado);
            } else {
                ProtocoloLicenciamento p = existe.get();
                p.setJson(resultado.getJson());
                p.setDtFiltro(dateFiltro);
                repository.save(p);
            }
        }
        
    }



    private void listarDatas(){
  
        Timestamp timestamp = repository.buscarDataMaxima();
    
    // Se o banco estiver vazio, define uma data padrão (ex: hoje)
        LocalDate ultimaData = (timestamp != null) ? 
                            timestamp.toLocalDateTime().toLocalDate() : 
                            LocalDate.now();


        ultimaData = ultimaData.plusDays(-1); ///pegue a data anterior
       
        LocalDate hoje = LocalDate.now(); //data de hoje

        while (!ultimaData.isAfter(hoje)) {
            realizarPesquisaPelaData(ultimaData);
            ultimaData = ultimaData.plusDays(1); // Incrementa um dia
         }
    }   
           
}


