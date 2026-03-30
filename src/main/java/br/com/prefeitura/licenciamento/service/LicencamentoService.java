package br.com.prefeitura.licenciamento.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import br.com.prefeitura.licenciamento.main.ESituacao;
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



@Service
public class LicencamentoService {

    private final WebClient webClient;
    private final String BASE_URL = "https://www.jucesp.sp.gov.br/Jucesp.Services/Licenciamentos/Licenciamento.svc?wsdl";
    
    // Credenciais conforme seu código VB.NET
    private static final String USUARIO_REDE_SIM = "prefeitura.redesim";
    private static final String SENHA_REDE_DIM = "@#RedeSim#@";

    private static final String USUARIO_DIADEMA = "diadema.redesim";
    private static final String SENHA_DIADMEA="161.redesim";

     @Autowired
    private EmpresaLicenciamentoRepository repository;

    public LicencamentoService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl(BASE_URL).build();
    }


    private boolean executando = false;
//@Scheduled(cron = "0 0 10 * * *") // todo dia às 10:00
//@Scheduled(cron = "0 */5 * * * *") // a cada 5
//@Scheduled(cron = "*/30 * * * * *") // a cada 30 segundo 
//@Scheduled(initialDelay = 0, fixedRate = 300000) // 5 minutos
public void executarAgendado() {

    if (executando) {
        System.out.println("⏳ Já está em execução, ignorando...");
        return;
    }

    try {
        executando = true;
        System.out.println("🚀 Iniciando execução...");
        run(new String[]{});
    } finally {
        executando = false;
    }

    System.out.println("Rodando");
   // run(new String[]{}); // reaproveita seu método
}


    /**
     * Realizar a iniciação do sistema
     * @param args
     * @throws Exception
     */
    /*public static void main(String[] args) throws Exception {
        WebClient.Builder builder = WebClient.builder();
        LicencamentoService service = new LicencamentoService(builder);
        service.run(args);
    }*/

    public void run(String[] args) {
        System.out.println("🚀 INICIANDO CONSULTA JUCESP...");
        LocalDate dataConsulta = LocalDate.of(2022, 10, 24);
    
        List<Long> lista = consultarProtocolosPorData(dataConsulta);
        System.out.println("\n✅ " + lista.size() + " PROTOCOLOS ENCONTRADOS: data do filtro " + dataConsulta);
        //System.out.println("-----------------------------------------------");
        //lista.forEach(p -> System.out.println("ID Protocolo: " + p));
        //System.out.println("-----------------------------------------------");
        

        System.out.println("-----------------------------------------------");
        System.out.println("Iniciando a pesquisa por registro");
        System.out.println("-----------------------------------------------");


        //aqui haverar um laço for
        Date dateFiltro = Date.from(dataConsulta.atStartOfDay(ZoneId.systemDefault()).toInstant());

        for(Long id : lista){

        //pesquisar se existe registros
         Optional<ProtocoloLicenciamento> existe = repository.findById(id.intValue());

          ProtocoloLicenciamento resultado = consultarSolicitacao(id);
            if(existe.isEmpty()){
                String razaoSocial = consultarDadosEmpresa(resultado.getNrProtocolo());
                resultado.setDsRazaoSocial(razaoSocial);
                resultado.setDtFiltro(dateFiltro);
                repository.save(resultado);
            }else{
                //apenas atualizar o json (caso hava alguma atualização)
                resultado.setDtFiltro(dateFiltro);
                resultado.setJson(resultado.getJson());
                repository.save(resultado);
            }
        }
    }

    private List<Long> consultarProtocolosPorData(LocalDate data) {
        String dataFormatada = data.format(DateTimeFormatter.ISO_LOCAL_DATE);

    // O Envelope XML (Mantendo o WS-Security que funcionou no SOAP UI)
        String soapEnvelope = 
            "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" " +
            "xmlns:juc=\"Jucesp.Services.Licenciamentos.Licenciamento\" " +
            "xmlns:ns=\"Jucesp.Services.Viabilidades.Data/01\" " +
            "xmlns:ns1=\"Jucesp.Services.Data/01\" " +
            "xmlns:ns2=\"Jucesp.Services.Licenciamentos.Licenciamento/01\">" +
            "   <soapenv:Header>" +
            "      <wsse:Security xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\">" +
            "         <wsse:UsernameToken>" +
            "            <wsse:Username>" + USUARIO_REDE_SIM + "</wsse:Username>" +
            "            <wsse:Password Type=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText\">" + SENHA_REDE_DIM + "</wsse:Password>" +
            "         </wsse:UsernameToken>" +
            "      </wsse:Security>" +
        "   </soapenv:Header>" +
        "   <soapenv:Body>" +
        "      <juc:ListarSolicitacoesPorData>" +
        "         <juc:dto>" +
        "            <ns:AuthenticationHeader>" +
        "               <ns1:Username>" + "diadema.redesim" + "</ns1:Username>" +
        "               <ns1:Password>" + "161.redesim" + "</ns1:Password>" +
        "            </ns:AuthenticationHeader>" +
        "            <ns2:DataInicial>" + dataFormatada + "</ns2:DataInicial>" +
        "            <ns2:DataFinal>" + dataFormatada + "</ns2:DataFinal>" +
        "         </juc:dto>" +
        "      </juc:ListarSolicitacoesPorData>" +
        "   </soapenv:Body>" +
        "</soapenv:Envelope>";

    try {
        String xml =  webClient.post()
            .uri("/basic") // Verifique se o BASE_URL termina com ou sem barra
            .header("Content-Type", "text/xml;charset=UTF-8")
            .header("SOAPAction", "Jucesp.Services.Licenciamentos.Licenciamento/ILicenciamento/ListarSolicitacoesPorData")
            .bodyValue(soapEnvelope)
            .retrieve()
            // Se o servidor retornar 4xx ou 5xx, vamos capturar o corpo do erro
            .onStatus(status -> status.isError(), response -> 
                response.bodyToMono(String.class).flatMap(errorBody -> {
                    System.err.println("❌ Erro do Servidor: " + errorBody);
                    return Mono.error(new RuntimeException("Status: " + response.statusCode()));
                })
            )
            .bodyToMono(String.class)
            .doOnNext(body -> {
                if(body == null || body.isEmpty()) System.out.println("⚠️ Recebido body vazio");
            })
            .block(); // Força a espera da resposta

            return  extrairProtocolos(xml);
            
    } catch (Exception e) {
        System.err.println("💥 Falha Crítica: " + e.getMessage());
        e.printStackTrace();
        return null;
    }
}

    private List<Long> extrairProtocolos(String xmlResponse) {
        //System.out.println(xmlResponse);
    List<Long> protocolos = new ArrayList<>();
    try {
        // Prepara o parser de XML
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        Document doc = factory.newDocumentBuilder().parse(new InputSource(new StringReader(xmlResponse)));
        
        XPath xPath = XPathFactory.newInstance().newXPath();
        
        // Expressão para pegar todos os nós 'long' independentemente do namespace
        String expression = "//*[local-name()='long']";
        
        NodeList nodeList = (NodeList) xPath.compile(expression).evaluate(doc, XPathConstants.NODESET);
        
        for (int i = 0; i < nodeList.getLength(); i++) {
            String valor = nodeList.item(i).getTextContent();
            protocolos.add(Long.parseLong(valor));
        }
    } catch (Exception e) {
        System.err.println("Erro ao processar protocolos: " + e.getMessage());
    }
    return protocolos;
}



public ProtocoloLicenciamento consultarSolicitacao(Long idSolicitacao) {
    String soapEnvelope = 
        "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" " +
        "xmlns:juc=\"Jucesp.Services.Licenciamentos.Licenciamento\" " +
        "xmlns:ns=\"Jucesp.Services.Viabilidades.Data/01\" " +
        "xmlns:ns1=\"Jucesp.Services.Data/01\" " +
        "xmlns:ns2=\"Jucesp.Services.Licenciamentos.Licenciamento/01\">" +
        "   <soapenv:Header>" +
        "      <wsse:Security xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\">" +
        "         <wsse:UsernameToken>" +
        "            <wsse:Username>" + USUARIO_REDE_SIM + "</wsse:Username>" +
        "            <wsse:Password Type=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText\">" + SENHA_REDE_DIM + "</wsse:Password>" +
        "         </wsse:UsernameToken>" +
        "      </wsse:Security>" +
        "   </soapenv:Header>" +
        "   <soapenv:Body>" +
        "      <juc:ConsultarSolicitacaoLicenciamento>" +
        "         <juc:dto>" +
        "            <ns:AuthenticationHeader>" +
        "               <ns1:Username>" + USUARIO_DIADEMA + "</ns1:Username>" +
        "               <ns1:Password>" + SENHA_DIADMEA + "</ns1:Password>" +
        "            </ns:AuthenticationHeader>" +
        "            <ns2:IdSolicitacaoLicenciamento>" + idSolicitacao + "</ns2:IdSolicitacaoLicenciamento>" +
        "         </juc:dto>" +
        "      </juc:ConsultarSolicitacaoLicenciamento>" +
        "   </soapenv:Body>" +
        "</soapenv:Envelope>";

    // Certifique-se que a BASE_URL é https://www.jucesp.sp.gov.br/Jucesp.Services/Licenciamentos/Licenciamento.svc/basic
    String xmlResponse = webClient.post()
            .uri("/basic") // Remova o ?wsdl daqui. Se a BASE_URL for o link completo, use ""
            .header("Content-Type", "text/xml;charset=UTF-8")
            .header("SOAPAction", "Jucesp.Services.Licenciamentos.Licenciamento/ILicenciamento/ConsultarSolicitacaoLicenciamento")
            .bodyValue(soapEnvelope)
            .retrieve()
            .bodyToMono(String.class)
            .block();

    return processarRespostaDetalhada(xmlResponse);
}


public String consultarDadosEmpresa(String nrProtocolo) {
    String soapEnvelope = 
        "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" " +
        "xmlns:juc=\"Jucesp.Services.Licenciamentos.Licenciamento\" " +
        "xmlns:ns=\"Jucesp.Services.Viabilidades.Data/01\" " +
        "xmlns:ns1=\"Jucesp.Services.Data/01\" " +
        "xmlns:ns2=\"Jucesp.Services.Licenciamentos.Licenciamento/01\">" +
        "   <soapenv:Header>" +
        "      <wsse:Security xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\">" +
        "         <wsse:UsernameToken>" +
        "            <wsse:Username>" + USUARIO_REDE_SIM + "</wsse:Username>" +
        "            <wsse:Password Type=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText\">" + SENHA_REDE_DIM + "</wsse:Password>" +
        "         </wsse:UsernameToken>" +
        "      </wsse:Security>" +
        "   </soapenv:Header>" +
        "   <soapenv:Body>" +
        "      <juc:ConsultarDadosEmpresa>" +
        "         <juc:dto>" +
        "            <ns:AuthenticationHeader>" +
        "               <ns1:Username>" + USUARIO_DIADEMA + "</ns1:Username>" +
        "               <ns1:Password>" + SENHA_DIADMEA + "</ns1:Password>" +
        "            </ns:AuthenticationHeader>" +
        "            <ns2:CNPJouProtocoloREDESIM>" + nrProtocolo + "</ns2:CNPJouProtocoloREDESIM>" +
        "         </juc:dto>" +
        "      </juc:ConsultarDadosEmpresa>" +
        "   </soapenv:Body>" +
        "</soapenv:Envelope>";

    // Certifique-se que a BASE_URL é https://www.jucesp.sp.gov.br/Jucesp.Services/Licenciamentos/Licenciamento.svc/basic
    String xmlResponse = webClient.post()
            .uri("/basic") // Remova o ?wsdl daqui. Se a BASE_URL for o link completo, use ""
            .header("Content-Type", "text/xml;charset=UTF-8")
            .header("SOAPAction", "Jucesp.Services.Licenciamentos.Licenciamento/ILicenciamento/ConsultarDadosEmpresa")
            .bodyValue(soapEnvelope)
            .retrieve()
            .bodyToMono(String.class)
            .block();

          
    return extrairRazaoSocial(xmlResponse);
}

    private String extrairRazaoSocial(String xml) {

    if (xml == null) return null;

    try {
        Document doc = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .parse(new InputSource(new StringReader(xml)));

        XPath xpath = XPathFactory.newInstance().newXPath();

        // 🔥 Extraindo RazaoSocial ignorando namespace
        String razaoSocial = xpath.evaluate("//*[local-name()='RazaoSocial']", doc);

        return razaoSocial;

    } catch (Exception e) {
        e.printStackTrace();
    }

    return null;
}


    private ProtocoloLicenciamento processarRespostaDetalhada(String xml) {
        if (xml == null) return null;
    
        try {
            Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder()
                .parse(new InputSource(new StringReader(xml)));
            XPath xpath = XPathFactory.newInstance().newXPath();

        // Extração dos campos solicitados
            String idSolicitacao = xpath.evaluate("//*[local-name()='IdSolicitacaoLicenca']", doc);
            String protocoloViabilidade = xpath.evaluate("//*[local-name()='ProtocoloViabilidade']", doc);
            String cnpj = xpath.evaluate("//*[local-name()='CNPJ']", doc);
            String primeiraDescricao = xpath.evaluate("//*[local-name()='SituacaoSolicitacaoEntity'][1]/*[local-name()='Descricao']", doc);


        // Conversão do nó específico para JSON
            XmlMapper xmlMapper = new XmlMapper();
            JsonNode fullNode = xmlMapper.readTree(new StringReader(xml));
        
        // Navega até o objeto de resultado
            JsonNode resultNode = fullNode.path("Body")
                                     .path("ConsultarSolicitacaoLicenciamentoResponse")
                                     .path("ConsultarSolicitacaoLicenciamentoResult");

            String campoJson = resultNode.toString();


            ProtocoloLicenciamento licenciamento = new ProtocoloLicenciamento();
            licenciamento.setNrProtocolo(protocoloViabilidade);
            licenciamento.setDsRazaoSocial("NÃO ENCONTRADO");
            licenciamento.setNrCnpj(cnpj);
            licenciamento.setId(Integer.parseInt(idSolicitacao));
            licenciamento.setDsObservacao(primeiraDescricao);
            licenciamento.setJson(campoJson);
            licenciamento.setDtRegistrado(new Date());
            licenciamento.setIcSituacao(ESituacao.AGUARDAR);

            return licenciamento;

        } catch (Exception e) {
            System.err.println("Erro ao processar XML: " + e.getMessage());
            return null;
        }
    }

}
