package br.com.prefeitura.licenciamento.service.ws;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import br.com.prefeitura.licenciamento.model.ProtocoloLicenciamento;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
public class JucespClient extends Base{

    private final WebClient webClient;

    public JucespClient(WebClient.Builder builder) {
        this.webClient = builder
                .baseUrl("https://www.jucesp.sp.gov.br/Jucesp.Services/Licenciamentos/Licenciamento.svc")
                .build();
    }

    public List<Long> consultarProtocolosPorData(LocalDate data) {
        String xml = chamarSoap(montarEnvelopeLista(data),
                "ListarSolicitacoesPorData");

        return XmlUtils.extrairProtocolos(xml);
    }

    public ProtocoloLicenciamento consultarSolicitacao(Long id) {
        String xml = chamarSoap(montarEnvelopeConsulta(id),
                "ConsultarSolicitacaoLicenciamento");

        return XmlUtils.processarDetalhe(xml);
    }

    public String consultarDadosEmpresa(String protocolo) {
        String xml = chamarSoap(montarEnvelopeEmpresa(protocolo),
                "ConsultarDadosEmpresa");

        return XmlUtils.extrairRazaoSocial(xml);
    }

    private String chamarSoap(String envelope, String action) {

        return webClient.post()
                .uri("/basic")
                .header("Content-Type", "text/xml;charset=UTF-8")
                .header("SOAPAction", action)
                .bodyValue(envelope)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }

    // 👉 aqui você reaproveita seus envelopes atuais
   private String montarEnvelopeLista(LocalDate data) {

    String dataFormatada = data.format(DateTimeFormatter.ISO_LOCAL_DATE);

    return
        "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" " +
        "xmlns:juc=\"Jucesp.Services.Licenciamentos.Licenciamento\" " +
        "xmlns:ns=\"Jucesp.Services.Viabilidades.Data/01\" " +
        "xmlns:ns1=\"Jucesp.Services.Data/01\" " +
        "xmlns:ns2=\"Jucesp.Services.Licenciamentos.Licenciamento/01\">" +

        "<soapenv:Header>" +
        "<wsse:Security xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\">" +
        "<wsse:UsernameToken>" +
        "<wsse:Username>" + USUARIO_REDE_SIM + "</wsse:Username>" +
        "<wsse:Password>" + SENHA_REDE_DIM + "</wsse:Password>" +
        "</wsse:UsernameToken>" +
        "</wsse:Security>" +
        "</soapenv:Header>" +

        "<soapenv:Body>" +
        "<juc:ListarSolicitacoesPorData>" +
        "<juc:dto>" +

        "<ns:AuthenticationHeader>" +
        "<ns1:Username>" + USUARIO_DIADEMA + "</ns1:Username>" +
        "<ns1:Password>" + SENHA_DIADMEA + "</ns1:Password>" +
        "</ns:AuthenticationHeader>" +

        "<ns2:DataInicial>" + "2026-01-01" + "</ns2:DataInicial>" +
        "<ns2:DataFinal>" + "2026-01-02" + "</ns2:DataFinal>" +

        "</juc:dto>" +
        "</juc:ListarSolicitacoesPorData>" +
        "</soapenv:Body>" +
        "</soapenv:Envelope>";
}
private String montarEnvelopeConsulta(Long id) {

    return
        "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" " +
        "xmlns:juc=\"Jucesp.Services.Licenciamentos.Licenciamento\" " +
        "xmlns:ns=\"Jucesp.Services.Viabilidades.Data/01\" " +
        "xmlns:ns1=\"Jucesp.Services.Data/01\" " +
        "xmlns:ns2=\"Jucesp.Services.Licenciamentos.Licenciamento/01\">" +

        "<soapenv:Header>" +
        "<wsse:Security xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\">" +
        "<wsse:UsernameToken>" +
        "<wsse:Username>" + USUARIO_REDE_SIM + "</wsse:Username>" +
        "<wsse:Password>" + SENHA_REDE_DIM + "</wsse:Password>" +
        "</wsse:UsernameToken>" +
        "</wsse:Security>" +
        "</soapenv:Header>" +

        "<soapenv:Body>" +
        "<juc:ConsultarSolicitacaoLicenciamento>" +
        "<juc:dto>" +

        "<ns:AuthenticationHeader>" +
        "<ns1:Username>" + USUARIO_DIADEMA + "</ns1:Username>" +
        "<ns1:Password>" + SENHA_DIADMEA + "</ns1:Password>" +
        "</ns:AuthenticationHeader>" +

        "<ns2:IdSolicitacaoLicenciamento>" + id + "</ns2:IdSolicitacaoLicenciamento>" +

        "</juc:dto>" +
        "</juc:ConsultarSolicitacaoLicenciamento>" +
        "</soapenv:Body>" +
        "</soapenv:Envelope>";
}
private String montarEnvelopeEmpresa(String protocolo) {

    return
        "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" " +
        "xmlns:juc=\"Jucesp.Services.Licenciamentos.Licenciamento\" " +
        "xmlns:ns=\"Jucesp.Services.Viabilidades.Data/01\" " +
        "xmlns:ns1=\"Jucesp.Services.Data/01\" " +
        "xmlns:ns2=\"Jucesp.Services.Licenciamentos.Licenciamento/01\">" +

        "<soapenv:Header>" +
        "<wsse:Security xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\">" +
        "<wsse:UsernameToken>" +
        "<wsse:Username>" + USUARIO_REDE_SIM + "</wsse:Username>" +
        "<wsse:Password>" + SENHA_REDE_DIM + "</wsse:Password>" +
        "</wsse:UsernameToken>" +
        "</wsse:Security>" +
        "</soapenv:Header>" +

        "<soapenv:Body>" +
        "<juc:ConsultarDadosEmpresa>" +
        "<juc:dto>" +

        "<ns:AuthenticationHeader>" +
        "<ns1:Username>" + USUARIO_DIADEMA + "</ns1:Username>" +
        "<ns1:Password>" + SENHA_DIADMEA + "</ns1:Password>" +
        "</ns:AuthenticationHeader>" +

        "<ns2:CNPJouProtocoloREDESIM>" + protocolo + "</ns2:CNPJouProtocoloREDESIM>" +

        "</juc:dto>" +
        "</juc:ConsultarDadosEmpresa>" +
        "</soapenv:Body>" +
        "</soapenv:Envelope>";
}
}
