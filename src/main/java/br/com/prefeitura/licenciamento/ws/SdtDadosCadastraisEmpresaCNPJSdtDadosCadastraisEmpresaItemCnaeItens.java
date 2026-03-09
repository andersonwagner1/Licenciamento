
package br.com.prefeitura.licenciamento.ws;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de Sdt_DadosCadastraisEmpresaCNPJ.Sdt_DadosCadastraisEmpresaItem.CnaeItens complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o contedo esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType name="Sdt_DadosCadastraisEmpresaCNPJ.Sdt_DadosCadastraisEmpresaItem.CnaeItens">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="NumeroCnae" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="PosicaoCnae" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Sdt_DadosCadastraisEmpresaCNPJ.Sdt_DadosCadastraisEmpresaItem.CnaeItens", propOrder = {
    "numeroCnae",
    "posicaoCnae"
})
public class SdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItemCnaeItens {

    @XmlElement(name = "NumeroCnae", required = true)
    protected String numeroCnae;
    @XmlElement(name = "PosicaoCnae", required = true)
    protected String posicaoCnae;

    /**
     * Obtm o valor da propriedade numeroCnae.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroCnae() {
        return numeroCnae;
    }

    /**
     * Define o valor da propriedade numeroCnae.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroCnae(String value) {
        this.numeroCnae = value;
    }

    /**
     * Obtm o valor da propriedade posicaoCnae.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPosicaoCnae() {
        return posicaoCnae;
    }

    /**
     * Define o valor da propriedade posicaoCnae.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPosicaoCnae(String value) {
        this.posicaoCnae = value;
    }

}
