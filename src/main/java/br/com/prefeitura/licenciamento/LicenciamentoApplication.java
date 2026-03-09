package br.com.prefeitura.licenciamento;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;


@SpringBootApplication(exclude = {SecurityAutoConfiguration.class}) // Desabilitar seguran�a
public class LicenciamentoApplication extends SpringBootServletInitializer {

    public static void main(String[] args) {
        SpringApplication.run(LicenciamentoApplication.class, args);
    }
}