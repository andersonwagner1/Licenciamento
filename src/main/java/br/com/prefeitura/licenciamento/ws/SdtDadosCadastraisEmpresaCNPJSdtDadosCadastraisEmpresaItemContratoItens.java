
package br.com.prefeitura.licenciamento.ws;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Classe Java de Sdt_DadosCadastraisEmpresaCNPJ.Sdt_DadosCadastraisEmpresaItem.ContratoItens complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o conte�do esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType name="Sdt_DadosCadastraisEmpresaCNPJ.Sdt_DadosCadastraisEmpresaItem.ContratoItens">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="NumeroContrato" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="DataContrato" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         &lt;element name="ObservacaoContrato" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Sdt_DadosCadastraisEmpresaCNPJ.Sdt_DadosCadastraisEmpresaItem.ContratoItens", propOrder = {
    "numeroContrato",
    "dataContrato",
    "observacaoContrato"
})
public class SdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItemContratoItens {

    @XmlElement(name = "NumeroContrato")
    protected String numeroContrato;
    @XmlElement(name = "DataContrato", required = true, nillable = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar dataContrato;
    @XmlElement(name = "ObservacaoContrato", required = true)
    protected String observacaoContrato;

    /**
     * Obt�m o valor da propriedade numeroContrato.
     * 
     */
    public String getNumeroContrato() {
        return numeroContrato;
    }
    
    /**
     * Define o valor da propriedade numeroContrato.
     * 
     */
    public void setNumeroContrato(String value) {
        this.numeroContrato = value;
    }

    /**
     * Obt�m o valor da propriedade dataContrato.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getDataContrato() {
        return dataContrato;
    }

    /**
     * Define o valor da propriedade dataContrato.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setDataContrato(XMLGregorianCalendar value) {
        this.dataContrato = value;
    }

    /**
     * Obt�m o valor da propriedade observacaoContrato.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getObservacaoContrato() {
        return observacaoContrato;
    }

    /**
     * Define o valor da propriedade observacaoContrato.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setObservacaoContrato(String value) {
        this.observacaoContrato = value;
    }

}
