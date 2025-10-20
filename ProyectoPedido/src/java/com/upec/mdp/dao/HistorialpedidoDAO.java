package com.upec.mdp.dao;

import com.upec.mdp.model.Historialpedido;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;

@Stateless
public class HistorialpedidoDAO {

    @PersistenceContext(unitName = "SistemaGestionMDPU")
    private EntityManager em;

    /**
     * Obtener todos los registros de historial de pedidos
     */
    public List<Historialpedido> findAll() {
        TypedQuery<Historialpedido> q = em.createQuery(
                "SELECT h FROM Historialpedido h ORDER BY h.historialID", Historialpedido.class);
        return q.getResultList();
    }

    /**
     * Buscar un historial de pedido por ID
     */
    public Historialpedido findById(Integer id) {
        return em.find(Historialpedido.class, id);
    }

    /**
     * Crear un nuevo historial de pedido
     */
    public void create(Historialpedido historialpedido) {
        em.persist(historialpedido);
    }

    /**
     * Actualizar un historial de pedido existente
     */
    public Historialpedido update(Historialpedido historialpedido) {
        return em.merge(historialpedido);
    }

    /**
     * Eliminar un historial de pedido por ID
     */
    public void delete(Integer id) {
        Historialpedido h = em.find(Historialpedido.class, id);
        if (h != null) {
            em.remove(h);
        }
    }
}
