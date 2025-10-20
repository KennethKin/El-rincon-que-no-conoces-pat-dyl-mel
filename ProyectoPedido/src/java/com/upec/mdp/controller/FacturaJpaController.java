/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.upec.mdp.controller;

import com.upec.mdp.controller.exceptions.NonexistentEntityException;
import com.upec.mdp.controller.exceptions.RollbackFailureException;
import com.upec.mdp.model.Factura;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import com.upec.mdp.model.Pedido;
import com.upec.mdp.model.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.transaction.UserTransaction;
import java.util.List;

/**
 *
 * @author Patrick
 */
public class FacturaJpaController implements Serializable {

    public FacturaJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Factura factura) throws RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Pedido pedidoID = factura.getPedidoID();
            if (pedidoID != null) {
                pedidoID = em.getReference(pedidoID.getClass(), pedidoID.getPedidoID());
                factura.setPedidoID(pedidoID);
            }
            Usuario usuarioID = factura.getUsuarioID();
            if (usuarioID != null) {
                usuarioID = em.getReference(usuarioID.getClass(), usuarioID.getUsuarioID());
                factura.setUsuarioID(usuarioID);
            }
            em.persist(factura);
            if (pedidoID != null) {
                pedidoID.getFacturaCollection().add(factura);
                pedidoID = em.merge(pedidoID);
            }
            if (usuarioID != null) {
                usuarioID.getFacturaCollection().add(factura);
                usuarioID = em.merge(usuarioID);
            }
            utx.commit();
        } catch (Exception ex) {
            try {
                utx.rollback();
            } catch (Exception re) {
                throw new RollbackFailureException("An error occurred attempting to roll back the transaction.", re);
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Factura factura) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Factura persistentFactura = em.find(Factura.class, factura.getFacturaID());
            Pedido pedidoIDOld = persistentFactura.getPedidoID();
            Pedido pedidoIDNew = factura.getPedidoID();
            Usuario usuarioIDOld = persistentFactura.getUsuarioID();
            Usuario usuarioIDNew = factura.getUsuarioID();
            if (pedidoIDNew != null) {
                pedidoIDNew = em.getReference(pedidoIDNew.getClass(), pedidoIDNew.getPedidoID());
                factura.setPedidoID(pedidoIDNew);
            }
            if (usuarioIDNew != null) {
                usuarioIDNew = em.getReference(usuarioIDNew.getClass(), usuarioIDNew.getUsuarioID());
                factura.setUsuarioID(usuarioIDNew);
            }
            factura = em.merge(factura);
            if (pedidoIDOld != null && !pedidoIDOld.equals(pedidoIDNew)) {
                pedidoIDOld.getFacturaCollection().remove(factura);
                pedidoIDOld = em.merge(pedidoIDOld);
            }
            if (pedidoIDNew != null && !pedidoIDNew.equals(pedidoIDOld)) {
                pedidoIDNew.getFacturaCollection().add(factura);
                pedidoIDNew = em.merge(pedidoIDNew);
            }
            if (usuarioIDOld != null && !usuarioIDOld.equals(usuarioIDNew)) {
                usuarioIDOld.getFacturaCollection().remove(factura);
                usuarioIDOld = em.merge(usuarioIDOld);
            }
            if (usuarioIDNew != null && !usuarioIDNew.equals(usuarioIDOld)) {
                usuarioIDNew.getFacturaCollection().add(factura);
                usuarioIDNew = em.merge(usuarioIDNew);
            }
            utx.commit();
        } catch (Exception ex) {
            try {
                utx.rollback();
            } catch (Exception re) {
                throw new RollbackFailureException("An error occurred attempting to roll back the transaction.", re);
            }
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = factura.getFacturaID();
                if (findFactura(id) == null) {
                    throw new NonexistentEntityException("The factura with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(Integer id) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Factura factura;
            try {
                factura = em.getReference(Factura.class, id);
                factura.getFacturaID();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The factura with id " + id + " no longer exists.", enfe);
            }
            Pedido pedidoID = factura.getPedidoID();
            if (pedidoID != null) {
                pedidoID.getFacturaCollection().remove(factura);
                pedidoID = em.merge(pedidoID);
            }
            Usuario usuarioID = factura.getUsuarioID();
            if (usuarioID != null) {
                usuarioID.getFacturaCollection().remove(factura);
                usuarioID = em.merge(usuarioID);
            }
            em.remove(factura);
            utx.commit();
        } catch (Exception ex) {
            try {
                utx.rollback();
            } catch (Exception re) {
                throw new RollbackFailureException("An error occurred attempting to roll back the transaction.", re);
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Factura> findFacturaEntities() {
        return findFacturaEntities(true, -1, -1);
    }

    public List<Factura> findFacturaEntities(int maxResults, int firstResult) {
        return findFacturaEntities(false, maxResults, firstResult);
    }

    private List<Factura> findFacturaEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Factura.class));
            Query q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public Factura findFactura(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Factura.class, id);
        } finally {
            em.close();
        }
    }

    public int getFacturaCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Factura> rt = cq.from(Factura.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
