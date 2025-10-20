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
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author Patrick
 */
@Entity
@Table(name = "repartidor")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Repartidor.findAll", query = "SELECT r FROM Repartidor r"),
    @NamedQuery(name = "Repartidor.findByRepartidorID", query = "SELECT r FROM Repartidor r WHERE r.repartidorID = :repartidorID"),
    @NamedQuery(name = "Repartidor.findByEstado", query = "SELECT r FROM Repartidor r WHERE r.estado = :estado"),
    @NamedQuery(name = "Repartidor.findByVehiculo", query = "SELECT r FROM Repartidor r WHERE r.vehiculo = :vehiculo")})
public class Repartidor implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "RepartidorID")
    private Integer repartidorID;
    @Size(max = 10)
    @Column(name = "Estado")
    private String estado;
    @Size(max = 50)
    @Column(name = "Vehiculo")
    private String vehiculo;
    @JoinColumn(name = "UsuarioID", referencedColumnName = "UsuarioID")
    @ManyToOne
    private Usuario usuarioID;
    @OneToMany(mappedBy = "repartidorID")
    private Collection<Asignacionpedido> asignacionpedidoCollection;

    public Repartidor() {
    }

    public Repartidor(Integer repartidorID) {
        this.repartidorID = repartidorID;
    }

    public Integer getRepartidorID() {
        return repartidorID;
    }

    public void setRepartidorID(Integer repartidorID) {
        this.repartidorID = repartidorID;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(String vehiculo) {
        this.vehiculo = vehiculo;
    }

    public Usuario getUsuarioID() {
        return usuarioID;
    }

    public void setUsuarioID(Usuario usuarioID) {
        this.usuarioID = usuarioID;
    }

    @XmlTransient
    public Collection<Asignacionpedido> getAsignacionpedidoCollection() {
        return asignacionpedidoCollection;
    }

    public void setAsignacionpedidoCollection(Collection<Asignacionpedido> asignacionpedidoCollection) {
        this.asignacionpedidoCollection = asignacionpedidoCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (repartidorID != null ? repartidorID.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Repartidor)) {
            return false;
        }
        Repartidor other = (Repartidor) object;
        if ((this.repartidorID == null && other.repartidorID != null) || (this.repartidorID != null && !this.repartidorID.equals(other.repartidorID))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.upec.mdp.model.Repartidor[ repartidorID=" + repartidorID + " ]";
    }
    
}
