package br.com.prefeitura.licenciamento.service.ws;

import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.xpath.*;

import java.io.StringReader;
import java.util.*;
import org.xml.sax.InputSource;

import br.com.prefeitura.licenciamento.model.ProtocoloLicenciamento;

public class XmlUtils {

    public static List<Long> extrairProtocolos(String xml) {
        List<Long> lista = new ArrayList<>();

        try {
            Document doc = DocumentBuilderFactory.newInstance()
                    .newDocumentBuilder()
                    .parse(new InputSource(new StringReader(xml)));

            XPath xpath = XPathFactory.newInstance().newXPath();

            NodeList nodes = (NodeList) xpath
                    .compile("//*[local-name()='long']")
                    .evaluate(doc, XPathConstants.NODESET);

            for (int i = 0; i < nodes.getLength(); i++) {
                lista.add(Long.parseLong(nodes.item(i).getTextContent()));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public static String extrairRazaoSocial(String xml) {
        try {
            Document doc = DocumentBuilderFactory.newInstance()
                    .newDocumentBuilder()
                    .parse(new InputSource(new StringReader(xml)));

            XPath xpath = XPathFactory.newInstance().newXPath();

            return xpath.evaluate("//*[local-name()='RazaoSocial']", doc);

        } catch (Exception e) {
            return null;
        }
    }

    public static ProtocoloLicenciamento processarDetalhe(String xml) {
        // 👉 reaproveita seu método atual aqui (copia ele)
        return new ProtocoloLicenciamento();
    }
}
