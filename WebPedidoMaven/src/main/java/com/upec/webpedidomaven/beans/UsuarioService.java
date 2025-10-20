/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package com.upec.webpedidomaven.beans;

import com.upec.webpedidomaven.Usuario;
import jakarta.ejb.Stateless;
import jakarta.ejb.LocalBean;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

/**
 *
 * @author Patrick
 */
@Stateless
@LocalBean
public class UsuarioService {
    
    @PersistenceContext(unitName = "MySQLPoolMdp")
    private EntityManager em;
    
    public void create(Usuario usuario) {
        em.persist(usuario);
    }
    
    public Usuario find(Integer id) {
        return em.find(Usuario.class, id);
    }
    
    public void update(Usuario usuario) {
        em.merge(usuario);
    }
    
    public void delete(Integer id) {
        Usuario u = em.find(Usuario.class, id);
        if(u != null) {
            em.remove(u);
        }
    }
    
    public List<Usuario> findAll() {
        return em.createQuery("SELECT u FROM Usuario u", Usuario.class).getResultList();
    }
}