package com.upec.mdp.dao;

import com.upec.mdp.model.Cliente;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;

@Stateless
public class ClienteDAO {

    @PersistenceContext(unitName = "SistemaGestionMDPU")
    private EntityManager em;

    /**
     * Obtener todos los clientes
     */
    public List<Cliente> findAll() {
        TypedQuery<Cliente> q = em.createQuery(
                "SELECT c FROM Cliente c ORDER BY c.clienteID", Cliente.class);
        return q.getResultList();
    }

    /**
     * Buscar un cliente por ID
     */
    public Cliente findById(Integer id) {
        return em.find(Cliente.class, id);
    }

    /**
     * Crear un nuevo cliente
     */
    public void create(Cliente cliente) {
        em.persist(cliente);
    }

    /**
     * Actualizar un cliente existente
     */
    public Cliente update(Cliente cliente) {
        return em.merge(cliente);
    }

    /**
     * Eliminar un cliente por ID
     */
    public void delete(Integer id) {
        Cliente c = em.find(Cliente.class, id);
        if (c != null) {
            em.remove(c);
        }
    }
}
