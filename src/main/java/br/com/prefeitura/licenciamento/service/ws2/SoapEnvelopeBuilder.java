package br.com.prefeitura.licenciamento.service.ws2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class SoapEnvelopeBuilder {

    private static final String USUARIO_REDE_SIM = "prefeitura.redesim";
    private static final String SENHA_REDE_DIM = "@#RedeSim#@";

    private static final String USUARIO_DIADEMA = "diadema.redesim";
    private static final String SENHA_DIADMEA = "161.redesim";

    private static String header() {
        return String.format(
            "<soapenv:Header>" +
                "<wsse:Security xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\">" +
                    "<wsse:UsernameToken>" +
                        "<wsse:Username>%s</wsse:Username>" +
                        "<wsse:Password>%s</wsse:Password>" +
                    "</wsse:UsernameToken>" +
                "</wsse:Security>" +
            "</soapenv:Header>",
            USUARIO_REDE_SIM,
            SENHA_REDE_DIM
        );
    }

    private static String authHeader() {
        return String.format(
            "<ns:AuthenticationHeader xmlns:ns=\"Jucesp.Services.Viabilidades.Data/01\">" +
                "<ns1:Username xmlns:ns1=\"Jucesp.Services.Data/01\">%s</ns1:Username>" +
                "<ns1:Password xmlns:ns1=\"Jucesp.Services.Data/01\">%s</ns1:Password>" +
            "</ns:AuthenticationHeader>",
            USUARIO_DIADEMA,
            SENHA_DIADMEA
        );
    }

    // =========================
    // LISTA
    // =========================
    public static String lista(LocalDate data) {

        String dataFormatada = data.atStartOfDay()
            .format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));

        return String.format(
            "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\">" +
                "%s" +
                "<soapenv:Body>" +
                    "<juc:ListarSolicitacoesPorData xmlns:juc=\"Jucesp.Services.Licenciamentos.Licenciamento\" " +
                        "xmlns:ns2=\"Jucesp.Services.Licenciamentos.Licenciamento/01\">" +
                        "<juc:dto>" +
                            "%s" +
                            "<ns2:DataInicial>%s</ns2:DataInicial>" +
                            "<ns2:DataFinal>%s</ns2:DataFinal>" +
                        "</juc:dto>" +
                    "</juc:ListarSolicitacoesPorData>" +
                "</soapenv:Body>" +
            "</soapenv:Envelope>",
            header(),
            authHeader(),
            dataFormatada,
            dataFormatada
        );
    }

    // =========================
    // CONSULTA
    // =========================
    public static String consulta(Long id) {
        return String.format(
            "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\">" +
                "%s" +
                "<soapenv:Body>" +
                    "<juc:ConsultarSolicitacaoLicenciamento xmlns:juc=\"Jucesp.Services.Licenciamentos.Licenciamento\" " +
                        "xmlns:ns2=\"Jucesp.Services.Licenciamentos.Licenciamento/01\">" +
                        "<juc:dto>" +
                            "%s" +
                            "<ns2:IdSolicitacaoLicenciamento>%s</ns2:IdSolicitacaoLicenciamento>" +
                        "</juc:dto>" +
                    "</juc:ConsultarSolicitacaoLicenciamento>" +
                "</soapenv:Body>" +
            "</soapenv:Envelope>",
            header(),
            authHeader(),
            id
        );
    }

    // =========================
    // EMPRESA
    // =========================
    public static String empresa(String protocolo) {
        return String.format(
            "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\">" +
                "%s" +
                "<soapenv:Body>" +
                    "<juc:ConsultarDadosEmpresa xmlns:juc=\"Jucesp.Services.Licenciamentos.Licenciamento\" " +
                        "xmlns:ns2=\"Jucesp.Services.Licenciamentos.Licenciamento/01\">" +
                        "<juc:dto>" +
                            "%s" +
                            "<ns2:CNPJouProtocoloREDESIM>%s</ns2:CNPJouProtocoloREDESIM>" +
                        "</juc:dto>" +
                    "</juc:ConsultarDadosEmpresa>" +
                "</soapenv:Body>" +
            "</soapenv:Envelope>",
            header(),
            authHeader(),
            protocolo
        );
    }
}