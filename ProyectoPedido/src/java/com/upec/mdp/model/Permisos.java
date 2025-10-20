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
import jakarta.persistence.Lob;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;

/**
 *
 * @author Patrick
 */
@Entity
@Table(name = "permisos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Permisos.findAll", query = "SELECT p FROM Permisos p"),
    @NamedQuery(name = "Permisos.findByPermisoID", query = "SELECT p FROM Permisos p WHERE p.permisoID = :permisoID"),
    @NamedQuery(name = "Permisos.findByNombrePermiso", query = "SELECT p FROM Permisos p WHERE p.nombrePermiso = :nombrePermiso")})
public class Permisos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "PermisoID")
    private Integer permisoID;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "NombrePermiso")
    private String nombrePermiso;
    @Lob
    @Size(max = 65535)
    @Column(name = "Descripcion")
    private String descripcion;

    public Permisos() {
    }

    public Permisos(Integer permisoID) {
        this.permisoID = permisoID;
    }

    public Permisos(Integer permisoID, String nombrePermiso) {
        this.permisoID = permisoID;
        this.nombrePermiso = nombrePermiso;
    }

    public Integer getPermisoID() {
        return permisoID;
    }

    public void setPermisoID(Integer permisoID) {
        this.permisoID = permisoID;
    }

    public String getNombrePermiso() {
        return nombrePermiso;
    }

    public void setNombrePermiso(String nombrePermiso) {
        this.nombrePermiso = nombrePermiso;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (permisoID != null ? permisoID.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Permisos)) {
            return false;
        }
        Permisos other = (Permisos) object;
        if ((this.permisoID == null && other.permisoID != null) || (this.permisoID != null && !this.permisoID.equals(other.permisoID))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.upec.mdp.model.Permisos[ permisoID=" + permisoID + " ]";
    }
    
}
