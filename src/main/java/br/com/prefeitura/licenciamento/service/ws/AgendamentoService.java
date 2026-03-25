package br.com.prefeitura.licenciamento.service.ws;

import org.springframework.boot.SpringApplication;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import br.com.prefeitura.licenciamento.service.LicencamentoService;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;
import java.time.LocalDate;

@Service
public class AgendamentoService {

    private final LicenciamentoService service;

    public AgendamentoService(LicenciamentoService service) {
        this.service = service;
    }

     /**
     * Realizar a iniciação do sistema
     * @param args
     * @throws Exception
     */
  public static void main(String[] args) {

        ApplicationContext context =  SpringApplication.run(br.com.prefeitura.licenciamento.LicenciamentoApplication.class, args);
        AgendamentoService agendamento = context.getBean(AgendamentoService.class);

        // Executa manualmente
        agendamento.executar();

        System.out.println("✅ Execução manual finalizada");
    }


    //@Scheduled(cron = "*/30 * * * * *")
    public void executar() {

        System.out.println("⏰ Iniciando agendamento...");

        LocalDate data = LocalDate.now().minusDays(1);
        service.processar(data);
    }
}