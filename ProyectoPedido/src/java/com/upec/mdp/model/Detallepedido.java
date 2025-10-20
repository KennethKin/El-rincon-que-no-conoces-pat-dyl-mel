/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.upec.mdp.model;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author Patrick
 */
@Entity
@Table(name = "detallepedido")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Detallepedido.findAll", query = "SELECT d FROM Detallepedido d"),
    @NamedQuery(name = "Detallepedido.findByDetallePedidoID", query = "SELECT d FROM Detallepedido d WHERE d.detallePedidoID = :detallePedidoID"),
    @NamedQuery(name = "Detallepedido.findByCantidad", query = "SELECT d FROM Detallepedido d WHERE d.cantidad = :cantidad"),
    @NamedQuery(name = "Detallepedido.findByPrecioUnitario", query = "SELECT d FROM Detallepedido d WHERE d.precioUnitario = :precioUnitario"),
    @NamedQuery(name = "Detallepedido.findBySubtotal", query = "SELECT d FROM Detallepedido d WHERE d.subtotal = :subtotal")})
public class Detallepedido implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "DetallePedidoID")
    private Integer detallePedidoID;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Cantidad")
    private int cantidad;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "PrecioUnitario")
    private BigDecimal precioUnitario;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Subtotal")
    private BigDecimal subtotal;
    @JoinColumn(name = "MenuID", referencedColumnName = "MenuID")
    @ManyToOne
    private Menu menuID;
    @JoinColumn(name = "PedidoID", referencedColumnName = "PedidoID")
    @ManyToOne
    private Pedido pedidoID;

    public Detallepedido() {
    }

    public Detallepedido(Integer detallePedidoID) {
        this.detallePedidoID = detallePedidoID;
    }

    public Detallepedido(Integer detallePedidoID, int cantidad, BigDecimal precioUnitario, BigDecimal subtotal) {
        this.detallePedidoID = detallePedidoID;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.subtotal = subtotal;
    }

    public Integer getDetallePedidoID() {
        return detallePedidoID;
    }

    public void setDetallePedidoID(Integer detallePedidoID) {
        this.detallePedidoID = detallePedidoID;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public Menu getMenuID() {
        return menuID;
    }

    public void setMenuID(Menu menuID) {
        this.menuID = menuID;
    }

    public Pedido getPedidoID() {
        return pedidoID;
    }

    public void setPedidoID(Pedido pedidoID) {
        this.pedidoID = pedidoID;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (detallePedidoID != null ? detallePedidoID.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Detallepedido)) {
            return false;
        }
        Detallepedido other = (Detallepedido) object;
        if ((this.detallePedidoID == null && other.detallePedidoID != null) || (this.detallePedidoID != null && !this.detallePedidoID.equals(other.detallePedidoID))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.upec.mdp.model.Detallepedido[ detallePedidoID=" + detallePedidoID + " ]";
    }
    
}
