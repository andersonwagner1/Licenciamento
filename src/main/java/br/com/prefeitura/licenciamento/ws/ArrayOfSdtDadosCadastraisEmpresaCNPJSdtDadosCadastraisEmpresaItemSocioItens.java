
package br.com.prefeitura.licenciamento.ws;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de ArrayOfSdt_DadosCadastraisEmpresaCNPJ.Sdt_DadosCadastraisEmpresaItem.SocioItens complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o contedo esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfSdt_DadosCadastraisEmpresaCNPJ.Sdt_DadosCadastraisEmpresaItem.SocioItens">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Sdt_DadosCadastraisEmpresaCNPJ.Sdt_DadosCadastraisEmpresaItem.SocioItens" type="{eAgata}Sdt_DadosCadastraisEmpresaCNPJ.Sdt_DadosCadastraisEmpresaItem.SocioItens" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfSdt_DadosCadastraisEmpresaCNPJ.Sdt_DadosCadastraisEmpresaItem.SocioItens", propOrder = {
    "sdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItemSocioItens"
})
public class ArrayOfSdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItemSocioItens {

    @XmlElement(name = "Sdt_DadosCadastraisEmpresaCNPJ.Sdt_DadosCadastraisEmpresaItem.SocioItens")
    protected List<SdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItemSocioItens> sdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItemSocioItens;

    /**
     * Gets the value of the sdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItemSocioItens property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the sdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItemSocioItens property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getSdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItemSocioItens().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItemSocioItens }
     * 
     * 
     */
    public List<SdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItemSocioItens> getSdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItemSocioItens() {
        if (sdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItemSocioItens == null) {
            sdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItemSocioItens = new ArrayList<SdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItemSocioItens>();
        }
        return this.sdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItemSocioItens;
    }

}
