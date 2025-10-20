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
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Patrick
 */
@Entity
@Table(name = "historialpedido")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Historialpedido.findAll", query = "SELECT h FROM Historialpedido h"),
    @NamedQuery(name = "Historialpedido.findByHistorialID", query = "SELECT h FROM Historialpedido h WHERE h.historialID = :historialID"),
    @NamedQuery(name = "Historialpedido.findByEstadoAnterior", query = "SELECT h FROM Historialpedido h WHERE h.estadoAnterior = :estadoAnterior"),
    @NamedQuery(name = "Historialpedido.findByEstadoNuevo", query = "SELECT h FROM Historialpedido h WHERE h.estadoNuevo = :estadoNuevo"),
    @NamedQuery(name = "Historialpedido.findByFechaCambio", query = "SELECT h FROM Historialpedido h WHERE h.fechaCambio = :fechaCambio")})
public class Historialpedido implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "HistorialID")
    private Integer historialID;
    @Size(max = 14)
    @Column(name = "EstadoAnterior")
    private String estadoAnterior;
    @Size(max = 14)
    @Column(name = "EstadoNuevo")
    private String estadoNuevo;
    @Column(name = "FechaCambio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCambio;
    @JoinColumn(name = "PedidoID", referencedColumnName = "PedidoID")
    @ManyToOne
    private Pedido pedidoID;
    @JoinColumn(name = "UsuarioModificadorID", referencedColumnName = "UsuarioID")
    @ManyToOne
    private Usuario usuarioModificadorID;

    public Historialpedido() {
    }

    public Historialpedido(Integer historialID) {
        this.historialID = historialID;
    }

    public Integer getHistorialID() {
        return historialID;
    }

    public void setHistorialID(Integer historialID) {
        this.historialID = historialID;
    }

    public String getEstadoAnterior() {
        return estadoAnterior;
    }

    public void setEstadoAnterior(String estadoAnterior) {
        this.estadoAnterior = estadoAnterior;
    }

    public String getEstadoNuevo() {
        return estadoNuevo;
    }

    public void setEstadoNuevo(String estadoNuevo) {
        this.estadoNuevo = estadoNuevo;
    }

    public Date getFechaCambio() {
        return fechaCambio;
    }

    public void setFechaCambio(Date fechaCambio) {
        this.fechaCambio = fechaCambio;
    }

    public Pedido getPedidoID() {
        return pedidoID;
    }

    public void setPedidoID(Pedido pedidoID) {
        this.pedidoID = pedidoID;
    }

    public Usuario getUsuarioModificadorID() {
        return usuarioModificadorID;
    }

    public void setUsuarioModificadorID(Usuario usuarioModificadorID) {
        this.usuarioModificadorID = usuarioModificadorID;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (historialID != null ? historialID.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Historialpedido)) {
            return false;
        }
        Historialpedido other = (Historialpedido) object;
        if ((this.historialID == null && other.historialID != null) || (this.historialID != null && !this.historialID.equals(other.historialID))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.upec.mdp.model.Historialpedido[ historialID=" + historialID + " ]";
    }
    
}
