package com.upec.mdp.dao;

import com.upec.mdp.model.Asignacionpedido;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;

@Stateless
public class AsignacionpedidoDAO {

    @PersistenceContext(unitName = "SistemaGestionMDPU")
    private EntityManager em;

    /**
     * Obtener todas las asignaciones de pedido
     */
    public List<Asignacionpedido> findAll() {
        TypedQuery<Asignacionpedido> q = em.createQuery(
                "SELECT a FROM Asignacionpedido a ORDER BY a.asignacionID", Asignacionpedido.class);
        return q.getResultList();
    }

    /**
     * Buscar una asignación por ID
     */
    public Asignacionpedido findById(Integer id) {
        return em.find(Asignacionpedido.class, id);
    }

    /**
     * Crear una nueva asignación
     */
    public void create(Asignacionpedido asignacionpedido) {
        em.persist(asignacionpedido);
    }

    /**
     * Actualizar una asignación existente
     */
    public Asignacionpedido update(Asignacionpedido asignacionpedido) {
        return em.merge(asignacionpedido);
    }

    /**
     * Eliminar una asignación por ID
     */
    public void delete(Integer id) {
        Asignacionpedido a = em.find(Asignacionpedido.class, id);
        if (a != null) {
            em.remove(a);
        }
    }
}
