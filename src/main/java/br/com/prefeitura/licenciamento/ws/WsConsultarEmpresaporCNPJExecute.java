
package br.com.prefeitura.licenciamento.ws;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de anonymous complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o conte?do esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Numerocnpj" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "numerocnpj"
})
@XmlRootElement(name = "wsConsultarEmpresaporCNPJ.Execute")
public class WsConsultarEmpresaporCNPJExecute {

    @XmlElement(name = "Numerocnpj", required = true)
    protected String numerocnpj;

    /**
     * Obt?m o valor da propriedade numerocnpj.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumerocnpj() {
        return numerocnpj;
    }

    /**
     * Define o valor da propriedade numerocnpj.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumerocnpj(String value) {
        this.numerocnpj = value;
    }

}
