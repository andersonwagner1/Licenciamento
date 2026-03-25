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
public class JucespXmlParser {

    public List<Long> extrairProtocolos(String xmlResponse) {
        List<Long> protocolos = new ArrayList<>();
        try {
            Document doc = parseXml(xmlResponse);
            XPath xPath = XPathFactory.newInstance().newXPath();
            NodeList nodeList = (NodeList) xPath.compile("//*[local-name()='long']").evaluate(doc, XPathConstants.NODESET);
            for (int i = 0; i < nodeList.getLength(); i++) {
                protocolos.add(Long.parseLong(nodeList.item(i).getTextContent()));
            }
        } catch (Exception e) {
            System.err.println("Erro ao extrair protocolos: " + e.getMessage());
        }
        return protocolos;
    }

    public String extrairRazaoSocial(String xml) {
        try {
            Document doc = parseXml(xml);
            return XPathFactory.newInstance().newXPath().evaluate("//*[local-name()='RazaoSocial']", doc);
        } catch (Exception e) { return "NÃO ENCONTRADO"; }
    }

    public ProtocoloLicenciamento parseDetalhes(String xml) {
        try {
            Document doc = parseXml(xml);
            XPath xpath = XPathFactory.newInstance().newXPath();
            
            ProtocoloLicenciamento p = new ProtocoloLicenciamento();
            p.setId(Integer.parseInt(xpath.evaluate("//*[local-name()='IdSolicitacaoLicenca']", doc)));
            p.setNrProtocolo(xpath.evaluate("//*[local-name()='ProtocoloViabilidade']", doc));
            p.setNrCnpj(xpath.evaluate("//*[local-name()='CNPJ']", doc));
            p.setDsObservacao(xpath.evaluate("//*[local-name()='SituacaoSolicitacaoEntity'][1]/*[local-name()='Descricao']", doc));
            
            XmlMapper xmlMapper = new XmlMapper();
            JsonNode resultNode = xmlMapper.readTree(new StringReader(xml)).path("Body")
                    .path("ConsultarSolicitacaoLicenciamentoResponse").path("ConsultarSolicitacaoLicenciamentoResult");
            
            p.setJson(resultNode.toString());
            return p;
        } catch (Exception e) { return null; }
    }

    private Document parseXml(String xml) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        return factory.newDocumentBuilder().parse(new InputSource(new StringReader(xml)));
    }
}