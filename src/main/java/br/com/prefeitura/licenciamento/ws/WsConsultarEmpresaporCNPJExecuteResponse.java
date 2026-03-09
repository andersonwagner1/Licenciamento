
package br.com.prefeitura.licenciamento.ws;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de anonymous complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o contedo esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Sdt_dadoscadastraisempresas" type="{eAgata}Sdt_DadosCadastraisEmpresaCNPJ.Sdt_DadosCadastraisEmpresaItem"/>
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
    "sdtDadoscadastraisempresas"
})
@XmlRootElement(name = "wsConsultarEmpresaporCNPJ.ExecuteResponse")
public class WsConsultarEmpresaporCNPJExecuteResponse {

    @XmlElement(name = "Sdt_dadoscadastraisempresas", required = true)
    protected SdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItem sdtDadoscadastraisempresas;

    /**
     * Obtm o valor da propriedade sdtDadoscadastraisempresas.
     * 
     * @return
     *     possible object is
     *     {@link SdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItem }
     *     
     */
    public SdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItem getSdtDadoscadastraisempresas() {
        return sdtDadoscadastraisempresas;
    }

    /**
     * Define o valor da propriedade sdtDadoscadastraisempresas.
     * 
     * @param value
     *     allowed object is
     *     {@link SdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItem }
     *     
     */
    public void setSdtDadoscadastraisempresas(SdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItem value) {
        this.sdtDadoscadastraisempresas = value;
    }

}
