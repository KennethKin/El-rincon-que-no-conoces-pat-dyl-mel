package com.upec.mdp.dao;

import com.upec.mdp.model.Detallepedido;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;

@Stateless
public class DetallepedidoDAO {

    @PersistenceContext(unitName = "SistemaGestionMDPU")
    private EntityManager em;

    /**
     * Obtener todos los detalles de pedido
     */
    public List<Detallepedido> findAll() {
        TypedQuery<Detallepedido> q = em.createQuery(
                "SELECT d FROM Detallepedido d ORDER BY d.detallePedidoID", Detallepedido.class);
        return q.getResultList();
    }

    /**
     * Buscar un detalle de pedido por ID
     */
    public Detallepedido findById(Integer id) {
        return em.find(Detallepedido.class, id);
    }

    /**
     * Crear un nuevo detalle de pedido
     */
    public void create(Detallepedido detallepedido) {
        em.persist(detallepedido);
    }

    /**
     * Actualizar un detalle de pedido existente
     */
    public Detallepedido update(Detallepedido detallepedido) {
        return em.merge(detallepedido);
    }

    /**
     * Eliminar un detalle de pedido por ID
     */
    public void delete(Integer id) {
        Detallepedido d = em.find(Detallepedido.class, id);
        if (d != null) {
            em.remove(d);
        }
    }
}
