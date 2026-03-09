
package br.com.prefeitura.licenciamento.ws;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Classe Java de Sdt_DadosCadastraisEmpresaCNPJ.Sdt_DadosCadastraisEmpresaItem.ServicoItens complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o contedo esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType name="Sdt_DadosCadastraisEmpresaCNPJ.Sdt_DadosCadastraisEmpresaItem.ServicoItens">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CodigoServico" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="TipoServico" type="{http://www.w3.org/2001/XMLSchema}byte"/>
 *         &lt;element name="SituacaoServico" type="{http://www.w3.org/2001/XMLSchema}byte"/>
 *         &lt;element name="DataInicioServico" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         &lt;element name="DataFimServico" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Sdt_DadosCadastraisEmpresaCNPJ.Sdt_DadosCadastraisEmpresaItem.ServicoItens", propOrder = {
    "codigoServico",
    "tipoServico",
    "situacaoServico",
    "dataInicioServico",
    "dataFimServico"
})
public class SdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItemServicoItens {

    @XmlElement(name = "CodigoServico", required = true)
    protected String codigoServico;
    @XmlElement(name = "TipoServico")
    protected byte tipoServico;
    @XmlElement(name = "SituacaoServico")
    protected byte situacaoServico;
    @XmlElement(name = "DataInicioServico", required = true, nillable = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar dataInicioServico;
    @XmlElement(name = "DataFimServico", required = true, nillable = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar dataFimServico;

    /**
     * Obtm o valor da propriedade codigoServico.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodigoServico() {
        return codigoServico;
    }

    /**
     * Define o valor da propriedade codigoServico.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodigoServico(String value) {
        this.codigoServico = value;
    }

    /**
     * Obtm o valor da propriedade tipoServico.
     * 
     */
    public byte getTipoServico() {
        return tipoServico;
    }

    /**
     * Define o valor da propriedade tipoServico.
     * 
     */
    public void setTipoServico(byte value) {
        this.tipoServico = value;
    }

    /**
     * Obtm o valor da propriedade situacaoServico.
     * 
     */
    public byte getSituacaoServico() {
        return situacaoServico;
    }

    /**
     * Define o valor da propriedade situacaoServico.
     * 
     */
    public void setSituacaoServico(byte value) {
        this.situacaoServico = value;
    }

    /**
     * Obtm o valor da propriedade dataInicioServico.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getDataInicioServico() {
        return dataInicioServico;
    }

    /**
     * Define o valor da propriedade dataInicioServico.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setDataInicioServico(XMLGregorianCalendar value) {
        this.dataInicioServico = value;
    }

    /**
     * Obtm o valor da propriedade dataFimServico.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getDataFimServico() {
        return dataFimServico;
    }

    /**
     * Define o valor da propriedade dataFimServico.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setDataFimServico(XMLGregorianCalendar value) {
        this.dataFimServico = value;
    }

}
