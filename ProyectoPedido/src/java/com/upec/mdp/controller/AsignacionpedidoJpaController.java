/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.upec.mdp.controller;

import com.upec.mdp.controller.exceptions.NonexistentEntityException;
import com.upec.mdp.controller.exceptions.RollbackFailureException;
import com.upec.mdp.model.Asignacionpedido;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import com.upec.mdp.model.Pedido;
import com.upec.mdp.model.Repartidor;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.transaction.UserTransaction;
import java.util.List;

/**
 *
 * @author Patrick
 */
public class AsignacionpedidoJpaController implements Serializable {

    public AsignacionpedidoJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Asignacionpedido asignacionpedido) throws RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Pedido pedidoID = asignacionpedido.getPedidoID();
            if (pedidoID != null) {
                pedidoID = em.getReference(pedidoID.getClass(), pedidoID.getPedidoID());
                asignacionpedido.setPedidoID(pedidoID);
            }
            Repartidor repartidorID = asignacionpedido.getRepartidorID();
            if (repartidorID != null) {
                repartidorID = em.getReference(repartidorID.getClass(), repartidorID.getRepartidorID());
                asignacionpedido.setRepartidorID(repartidorID);
            }
            em.persist(asignacionpedido);
            if (pedidoID != null) {
                pedidoID.getAsignacionpedidoCollection().add(asignacionpedido);
                pedidoID = em.merge(pedidoID);
            }
            if (repartidorID != null) {
                repartidorID.getAsignacionpedidoCollection().add(asignacionpedido);
                repartidorID = em.merge(repartidorID);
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

    public void edit(Asignacionpedido asignacionpedido) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Asignacionpedido persistentAsignacionpedido = em.find(Asignacionpedido.class, asignacionpedido.getAsignacionID());
            Pedido pedidoIDOld = persistentAsignacionpedido.getPedidoID();
            Pedido pedidoIDNew = asignacionpedido.getPedidoID();
            Repartidor repartidorIDOld = persistentAsignacionpedido.getRepartidorID();
            Repartidor repartidorIDNew = asignacionpedido.getRepartidorID();
            if (pedidoIDNew != null) {
                pedidoIDNew = em.getReference(pedidoIDNew.getClass(), pedidoIDNew.getPedidoID());
                asignacionpedido.setPedidoID(pedidoIDNew);
            }
            if (repartidorIDNew != null) {
                repartidorIDNew = em.getReference(repartidorIDNew.getClass(), repartidorIDNew.getRepartidorID());
                asignacionpedido.setRepartidorID(repartidorIDNew);
            }
            asignacionpedido = em.merge(asignacionpedido);
            if (pedidoIDOld != null && !pedidoIDOld.equals(pedidoIDNew)) {
                pedidoIDOld.getAsignacionpedidoCollection().remove(asignacionpedido);
                pedidoIDOld = em.merge(pedidoIDOld);
            }
            if (pedidoIDNew != null && !pedidoIDNew.equals(pedidoIDOld)) {
                pedidoIDNew.getAsignacionpedidoCollection().add(asignacionpedido);
                pedidoIDNew = em.merge(pedidoIDNew);
            }
            if (repartidorIDOld != null && !repartidorIDOld.equals(repartidorIDNew)) {
                repartidorIDOld.getAsignacionpedidoCollection().remove(asignacionpedido);
                repartidorIDOld = em.merge(repartidorIDOld);
            }
            if (repartidorIDNew != null && !repartidorIDNew.equals(repartidorIDOld)) {
                repartidorIDNew.getAsignacionpedidoCollection().add(asignacionpedido);
                repartidorIDNew = em.merge(repartidorIDNew);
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
                Integer id = asignacionpedido.getAsignacionID();
                if (findAsignacionpedido(id) == null) {
                    throw new NonexistentEntityException("The asignacionpedido with id " + id + " no longer exists.");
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
            Asignacionpedido asignacionpedido;
            try {
                asignacionpedido = em.getReference(Asignacionpedido.class, id);
                asignacionpedido.getAsignacionID();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The asignacionpedido with id " + id + " no longer exists.", enfe);
            }
            Pedido pedidoID = asignacionpedido.getPedidoID();
            if (pedidoID != null) {
                pedidoID.getAsignacionpedidoCollection().remove(asignacionpedido);
                pedidoID = em.merge(pedidoID);
            }
            Repartidor repartidorID = asignacionpedido.getRepartidorID();
            if (repartidorID != null) {
                repartidorID.getAsignacionpedidoCollection().remove(asignacionpedido);
                repartidorID = em.merge(repartidorID);
            }
            em.remove(asignacionpedido);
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

    public List<Asignacionpedido> findAsignacionpedidoEntities() {
        return findAsignacionpedidoEntities(true, -1, -1);
    }

    public List<Asignacionpedido> findAsignacionpedidoEntities(int maxResults, int firstResult) {
        return findAsignacionpedidoEntities(false, maxResults, firstResult);
    }

    private List<Asignacionpedido> findAsignacionpedidoEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Asignacionpedido.class));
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

    public Asignacionpedido findAsignacionpedido(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Asignacionpedido.class, id);
        } finally {
            em.close();
        }
    }

    public int getAsignacionpedidoCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Asignacionpedido> rt = cq.from(Asignacionpedido.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
