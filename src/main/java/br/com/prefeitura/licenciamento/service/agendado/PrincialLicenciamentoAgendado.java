package br.com.prefeitura.licenciamento.service.agendado;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.SpringApplication;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import br.com.prefeitura.licenciamento.service.ws.AbreProcessoSolar;
import br.com.prefeitura.licenciamento.service.ws.ComunicaJucesp;
import br.com.prefeitura.licenciamento.service.ws.TrataCnaeAltoRisco;

//import org.springframework.context.ApplicationContext;

import java.io.IOException;
import java.sql.SQLException;

@Service
public class PrincialLicenciamentoAgendado {

    @Autowired private ComunicaJucesp comunicaDadosJucesp;
    @Autowired  TrataCnaeAltoRisco incluirCnaesAltoRisco;
    @Autowired private AbreProcessoSolar abreProcessoSolar;

    private boolean executando = false;

    //@Scheduled(cron = "*/30 * * * * *")
    @Scheduled(cron = "0 0 12 * * *")
    //@Scheduled(initialDelay = 0, fixedRate = 300000)
    public void executarAgendado() throws SQLException, IOException, InterruptedException {
        System.out.println("Iniciando as tarefas agendadas na data: " + java.time.LocalDateTime.now());
        if (executando) return;
            try {
                executando = true;
                run();
            } finally {
                executando = false;
            }
    }


    /*Metodo para rodar main */
   /*  public static void main(String[] args) throws SQLException, IOException, InterruptedException {

        ApplicationContext context =  SpringApplication.run(br.com.prefeitura.licenciamento.LicenciamentoApplication.class, args);
        PrincialLicenciamentoAgendado agendamento = context.getBean(PrincialLicenciamentoAgendado.class);

        // Executa manualmente
        agendamento.executarAgendado();

        System.out.println("✅ Execução manual finalizada");
    }
*/
    /**
     * Iniciar a execução do sistema
     * @throws SQLException 
     * @throws InterruptedException 
     * @throws IOException 
     */
    public void run() throws SQLException, IOException, InterruptedException {

        System.out.println("✅ Rodando as 12 horas Iniciando execução agendada...");
        comunicaDadosJucesp.executar();
        System.out.println("Iniciando a pesquisa por CNAEs de alto risco...");
        incluirCnaesAltoRisco.iniciarProcedimento();
        System.out.println("realizar a carga de processo no solar");
        //abreProcessoSolar.iniciarProcedimento();
        System.out.println("Execução agendada finalizada.");
       
    }
}


