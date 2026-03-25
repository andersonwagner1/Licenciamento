package br.com.prefeitura.licenciamento.service.ws2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import br.com.prefeitura.licenciamento.model.ProtocoloLicenciamento;
import br.com.prefeitura.licenciamento.repository.EmpresaLicenciamentoRepository;

import org.w3c.dom.Document;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;


import java.io.StringReader;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import reactor.core.publisher.Mono;


import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Component
public class JucespSoapClient {
    private final WebClient webClient;
    private static final String BASE_URL = "https://www.jucesp.sp.gov.br/Jucesp.Services/Licenciamentos/Licenciamento.svc?wsdl";
    
    private static final String USUARIO_REDE_SIM = "prefeitura.redesim";
    private static final String SENHA_REDE_DIM = "@#RedeSim#@";
    private static final String USUARIO_DIADEMA = "diadema.redesim";
    private static final String SENHA_DIADMEA = "161.redesim";

    public JucespSoapClient(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl(BASE_URL).build();
    }

    private String getHeaderSecurity() {
        return "<wsse:Security xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\">" +
               "<wsse:UsernameToken><wsse:Username>" + USUARIO_REDE_SIM + "</wsse:Username>" +
               "<wsse:Password Type=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText\">" + SENHA_REDE_DIM + "</wsse:Password>" +
               "</wsse:UsernameToken></wsse:Security>";
    }

    private String getAuthHeader() {
        return "<ns:AuthenticationHeader><ns1:Username>" + USUARIO_DIADEMA + "</ns1:Username>" +
               "<ns1:Password>" + SENHA_DIADMEA + "</ns1:Password></ns:AuthenticationHeader>";
    }

    public String callSoapAction(String action, String bodyContent) {
        String envelope = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" " +
                "xmlns:juc=\"Jucesp.Services.Licenciamentos.Licenciamento\" " +
                "xmlns:ns=\"Jucesp.Services.Viabilidades.Data/01\" " +
                "xmlns:ns1=\"Jucesp.Services.Data/01\" " +
                "xmlns:ns2=\"Jucesp.Services.Licenciamentos.Licenciamento/01\">" +
                "<soapenv:Header>" + getHeaderSecurity() + "</soapenv:Header>" +
                "<soapenv:Body>" + bodyContent + "</soapenv:Body></soapenv:Envelope>";

        return webClient.post()
                .uri("/basic")
                .header("Content-Type", "text/xml;charset=UTF-8")
                .header("SOAPAction", "Jucesp.Services.Licenciamentos.Licenciamento/ILicenciamento/" + action)
                .bodyValue(envelope)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }

    public String buildListarProtocolosXml(String data) {
        return "<juc:ListarSolicitacoesPorData><juc:dto>" + getAuthHeader() +
               "<ns2:DataInicial>" + data + "</ns2:DataInicial>" +
               "<ns2:DataFinal>" + data + "</ns2:DataFinal></juc:dto></juc:ListarSolicitacoesPorData>";
    }

    public String buildConsultarSolicitacaoXml(Long id) {
        return "<juc:ConsultarSolicitacaoLicenciamento><juc:dto>" + getAuthHeader() +
               "<ns2:IdSolicitacaoLicenciamento>" + id + "</ns2:IdSolicitacaoLicenciamento></juc:dto></juc:ConsultarSolicitacaoLicenciamento>";
    }

    public String buildConsultarDadosEmpresaXml(String protocolo) {
        return "<juc:ConsultarDadosEmpresa><juc:dto>" + getAuthHeader() +
               "<ns2:CNPJouProtocoloREDESIM>" + protocolo + "</ns2:CNPJouProtocoloREDESIM></juc:dto></juc:ConsultarDadosEmpresa>";
    }
}