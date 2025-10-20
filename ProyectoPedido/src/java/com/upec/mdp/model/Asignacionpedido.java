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
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;

/**
 *
 * @author Patrick
 */
@Entity
@Table(name = "asignacionpedido")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Asignacionpedido.findAll", query = "SELECT a FROM Asignacionpedido a"),
    @NamedQuery(name = "Asignacionpedido.findByAsignacionID", query = "SELECT a FROM Asignacionpedido a WHERE a.asignacionID = :asignacionID"),
    @NamedQuery(name = "Asignacionpedido.findByEstado", query = "SELECT a FROM Asignacionpedido a WHERE a.estado = :estado")})
public class Asignacionpedido implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "AsignacionID")
    private Integer asignacionID;
    @Size(max = 9)
    @Column(name = "Estado")
    private String estado;
    @JoinColumn(name = "PedidoID", referencedColumnName = "PedidoID")
    @ManyToOne
    private Pedido pedidoID;
    @JoinColumn(name = "RepartidorID", referencedColumnName = "RepartidorID")
    @ManyToOne
    private Repartidor repartidorID;

    public Asignacionpedido() {
    }

    public Asignacionpedido(Integer asignacionID) {
        this.asignacionID = asignacionID;
    }

    public Integer getAsignacionID() {
        return asignacionID;
    }

    public void setAsignacionID(Integer asignacionID) {
        this.asignacionID = asignacionID;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Pedido getPedidoID() {
        return pedidoID;
    }

    public void setPedidoID(Pedido pedidoID) {
        this.pedidoID = pedidoID;
    }

    public Repartidor getRepartidorID() {
        return repartidorID;
    }

    public void setRepartidorID(Repartidor repartidorID) {
        this.repartidorID = repartidorID;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (asignacionID != null ? asignacionID.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Asignacionpedido)) {
            return false;
        }
        Asignacionpedido other = (Asignacionpedido) object;
        if ((this.asignacionID == null && other.asignacionID != null) || (this.asignacionID != null && !this.asignacionID.equals(other.asignacionID))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.upec.mdp.model.Asignacionpedido[ asignacionID=" + asignacionID + " ]";
    }
    
}
