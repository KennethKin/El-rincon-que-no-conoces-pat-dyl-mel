/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.upec.webpedidomaven;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author Patrick
 */
@Entity
@Table(name = "restaurante")
@NamedQueries({
    @NamedQuery(name = "Restaurante.findAll", query = "SELECT r FROM Restaurante r"),
    @NamedQuery(name = "Restaurante.findByRestauranteID", query = "SELECT r FROM Restaurante r WHERE r.restauranteID = :restauranteID"),
    @NamedQuery(name = "Restaurante.findByNombre", query = "SELECT r FROM Restaurante r WHERE r.nombre = :nombre"),
    @NamedQuery(name = "Restaurante.findByCategoria", query = "SELECT r FROM Restaurante r WHERE r.categoria = :categoria"),
    @NamedQuery(name = "Restaurante.findByImagen", query = "SELECT r FROM Restaurante r WHERE r.imagen = :imagen")})
public class Restaurante implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "RestauranteID")
    private Integer restauranteID;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "Nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "Direccion")
    private String direccion;
    @Lob
    @Size(max = 65535)
    @Column(name = "Descripcion")
    private String descripcion;
    @Size(max = 50)
    @Column(name = "Categoria")
    private String categoria;
    @Size(max = 255)
    @Column(name = "Imagen")
    private String imagen;
    @JoinColumn(name = "PropietarioID", referencedColumnName = "UsuarioID")
    @ManyToOne
    private Usuario propietarioID;
    @OneToMany(mappedBy = "restauranteID")
    private List<Pedido> pedidoList;
    @OneToMany(mappedBy = "restauranteID")
    private List<Menu> menuList;

    public Restaurante() {
    }

    public Restaurante(Integer restauranteID) {
        this.restauranteID = restauranteID;
    }

    public Restaurante(Integer restauranteID, String nombre, String direccion) {
        this.restauranteID = restauranteID;
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public Integer getRestauranteID() {
        return restauranteID;
    }

    public void setRestauranteID(Integer restauranteID) {
        this.restauranteID = restauranteID;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public Usuario getPropietarioID() {
        return propietarioID;
    }

    public void setPropietarioID(Usuario propietarioID) {
        this.propietarioID = propietarioID;
    }

    public List<Pedido> getPedidoList() {
        return pedidoList;
    }

    public void setPedidoList(List<Pedido> pedidoList) {
        this.pedidoList = pedidoList;
    }

    public List<Menu> getMenuList() {
        return menuList;
    }

    public void setMenuList(List<Menu> menuList) {
        this.menuList = menuList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (restauranteID != null ? restauranteID.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Restaurante)) {
            return false;
        }
        Restaurante other = (Restaurante) object;
        if ((this.restauranteID == null && other.restauranteID != null) || (this.restauranteID != null && !this.restauranteID.equals(other.restauranteID))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.upec.webpedidomaven.Restaurante[ restauranteID=" + restauranteID + " ]";
    }
    
}
