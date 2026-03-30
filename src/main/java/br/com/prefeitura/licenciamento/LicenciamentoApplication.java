package br.com.prefeitura.licenciamento;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.scheduling.annotation.EnableScheduling;


@SpringBootApplication(exclude = {SecurityAutoConfiguration.class}) // Desabilitar seguran�a
@EnableScheduling // 👈 ISSO AQUI FALTAVA
public class LicenciamentoApplication extends SpringBootServletInitializer {

    //Lembrando que o sistema tem o sistema de agendamento

    public static void main(String[] args) {
        SpringApplication.run(LicenciamentoApplication.class, args);
    }
}