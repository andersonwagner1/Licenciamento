
package br.com.prefeitura.licenciamento.ws;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Classe Java de Sdt_DadosCadastraisEmpresaCNPJ.Sdt_DadosCadastraisEmpresaItem.GrupoSubgrupoAtividadeItens complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o contedo esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType name="Sdt_DadosCadastraisEmpresaCNPJ.Sdt_DadosCadastraisEmpresaItem.GrupoSubgrupoAtividadeItens">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CodigoGrupoAtividade" type="{http://www.w3.org/2001/XMLSchema}short"/>
 *         &lt;element name="CodigoSubgrupoAtividade" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="CodigoAtividade" type="{http://www.w3.org/2001/XMLSchema}short"/>
 *         &lt;element name="TipoAtividade" type="{http://www.w3.org/2001/XMLSchema}byte"/>
 *         &lt;element name="DataInicioAtividade" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Sdt_DadosCadastraisEmpresaCNPJ.Sdt_DadosCadastraisEmpresaItem.GrupoSubgrupoAtividadeItens", propOrder = {
    "codigoGrupoAtividade",
    "codigoSubgrupoAtividade",
    "codigoAtividade",
    "tipoAtividade",
    "dataInicioAtividade"
})
public class SdtDadosCadastraisEmpresaCNPJSdtDadosCadastraisEmpresaItemGrupoSubgrupoAtividadeItens {

    @XmlElement(name = "CodigoGrupoAtividade")
    protected short codigoGrupoAtividade;
    @XmlElement(name = "CodigoSubgrupoAtividade")
    protected int codigoSubgrupoAtividade;
    @XmlElement(name = "CodigoAtividade")
    protected short codigoAtividade;
    @XmlElement(name = "TipoAtividade")
    protected byte tipoAtividade;
    @XmlElement(name = "DataInicioAtividade", required = true, nillable = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar dataInicioAtividade;

    /**
     * Obtm o valor da propriedade codigoGrupoAtividade.
     * 
     */
    public short getCodigoGrupoAtividade() {
        return codigoGrupoAtividade;
    }

    /**
     * Define o valor da propriedade codigoGrupoAtividade.
     * 
     */
    public void setCodigoGrupoAtividade(short value) {
        this.codigoGrupoAtividade = value;
    }

    /**
     * Obtm o valor da propriedade codigoSubgrupoAtividade.
     * 
     */
    public int getCodigoSubgrupoAtividade() {
        return codigoSubgrupoAtividade;
    }

    /**
     * Define o valor da propriedade codigoSubgrupoAtividade.
     * 
     */
    public void setCodigoSubgrupoAtividade(int value) {
        this.codigoSubgrupoAtividade = value;
    }

    /**
     * Obtm o valor da propriedade codigoAtividade.
     * 
     */
    public short getCodigoAtividade() {
        return codigoAtividade;
    }

    /**
     * Define o valor da propriedade codigoAtividade.
     * 
     */
    public void setCodigoAtividade(short value) {
        this.codigoAtividade = value;
    }

    /**
     * Obtm o valor da propriedade tipoAtividade.
     * 
     */
    public byte getTipoAtividade() {
        return tipoAtividade;
    }

    /**
     * Define o valor da propriedade tipoAtividade.
     * 
     */
    public void setTipoAtividade(byte value) {
        this.tipoAtividade = value;
    }

    /**
     * Obtm o valor da propriedade dataInicioAtividade.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getDataInicioAtividade() {
        return dataInicioAtividade;
    }

    /**
     * Define o valor da propriedade dataInicioAtividade.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setDataInicioAtividade(XMLGregorianCalendar value) {
        this.dataInicioAtividade = value;
    }

}
