package com.upec.mdp.dao;

import com.upec.mdp.model.Usuario;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;

@Stateless
public class UsuarioDAO {

    @PersistenceContext(unitName = "SistemaGestionMDPU")
    private EntityManager em;

    /**
     * Obtener todos los usuarios
     */
    public List<Usuario> findAll() {
        TypedQuery<Usuario> q = em.createQuery(
                "SELECT u FROM Usuario u ORDER BY u.usuarioID", Usuario.class);
        return q.getResultList();
    }

    /**
     * Buscar un usuario por ID
     */
    public Usuario findById(Integer id) {
        return em.find(Usuario.class, id);
    }

    /**
     * Crear un nuevo usuario
     */
    public void create(Usuario usuario) {
        em.persist(usuario);
    }

    /**
     * Actualizar un usuario existente
     */
    public Usuario update(Usuario usuario) {
        return em.merge(usuario);
    }

    /**
     * Eliminar un usuario por ID
     */
    public void delete(Integer id) {
        Usuario u = em.find(Usuario.class, id);
        if (u != null) {
            em.remove(u);
        }
    }
}
