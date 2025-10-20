package com.upec.mdp.dao;

import com.upec.mdp.model.Factura;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;

@Stateless
public class FacturaDAO {

    @PersistenceContext(unitName = "SistemaGestionMDPU")
    private EntityManager em;

    /**
     * Obtener todas las facturas
     */
    public List<Factura> findAll() {
        TypedQuery<Factura> q = em.createQuery(
                "SELECT f FROM Factura f ORDER BY f.facturaID", Factura.class);
        return q.getResultList();
    }

    /**
     * Buscar una factura por ID
     */
    public Factura findById(Integer id) {
        return em.find(Factura.class, id);
    }

    /**
     * Crear una nueva factura
     */
    public void create(Factura factura) {
        em.persist(factura);
    }

    /**
     * Actualizar una factura existente
     */
    public Factura update(Factura factura) {
        return em.merge(factura);
    }

    /**
     * Eliminar una factura por ID
     */
    public void delete(Integer id) {
        Factura f = em.find(Factura.class, id);
        if (f != null) {
            em.remove(f);
        }
    }
}
