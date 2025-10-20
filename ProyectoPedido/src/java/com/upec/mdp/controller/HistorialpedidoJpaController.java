/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.upec.mdp.controller;

import com.upec.mdp.controller.exceptions.NonexistentEntityException;
import com.upec.mdp.controller.exceptions.RollbackFailureException;
import com.upec.mdp.model.Historialpedido;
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
public class HistorialpedidoJpaController implements Serializable {

    public HistorialpedidoJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Historialpedido historialpedido) throws RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Pedido pedidoID = historialpedido.getPedidoID();
            if (pedidoID != null) {
                pedidoID = em.getReference(pedidoID.getClass(), pedidoID.getPedidoID());
                historialpedido.setPedidoID(pedidoID);
            }
            Usuario usuarioModificadorID = historialpedido.getUsuarioModificadorID();
            if (usuarioModificadorID != null) {
                usuarioModificadorID = em.getReference(usuarioModificadorID.getClass(), usuarioModificadorID.getUsuarioID());
                historialpedido.setUsuarioModificadorID(usuarioModificadorID);
            }
            em.persist(historialpedido);
            if (pedidoID != null) {
                pedidoID.getHistorialpedidoCollection().add(historialpedido);
                pedidoID = em.merge(pedidoID);
            }
            if (usuarioModificadorID != null) {
                usuarioModificadorID.getHistorialpedidoCollection().add(historialpedido);
                usuarioModificadorID = em.merge(usuarioModificadorID);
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

    public void edit(Historialpedido historialpedido) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Historialpedido persistentHistorialpedido = em.find(Historialpedido.class, historialpedido.getHistorialID());
            Pedido pedidoIDOld = persistentHistorialpedido.getPedidoID();
            Pedido pedidoIDNew = historialpedido.getPedidoID();
            Usuario usuarioModificadorIDOld = persistentHistorialpedido.getUsuarioModificadorID();
            Usuario usuarioModificadorIDNew = historialpedido.getUsuarioModificadorID();
            if (pedidoIDNew != null) {
                pedidoIDNew = em.getReference(pedidoIDNew.getClass(), pedidoIDNew.getPedidoID());
                historialpedido.setPedidoID(pedidoIDNew);
            }
            if (usuarioModificadorIDNew != null) {
                usuarioModificadorIDNew = em.getReference(usuarioModificadorIDNew.getClass(), usuarioModificadorIDNew.getUsuarioID());
                historialpedido.setUsuarioModificadorID(usuarioModificadorIDNew);
            }
            historialpedido = em.merge(historialpedido);
            if (pedidoIDOld != null && !pedidoIDOld.equals(pedidoIDNew)) {
                pedidoIDOld.getHistorialpedidoCollection().remove(historialpedido);
                pedidoIDOld = em.merge(pedidoIDOld);
            }
            if (pedidoIDNew != null && !pedidoIDNew.equals(pedidoIDOld)) {
                pedidoIDNew.getHistorialpedidoCollection().add(historialpedido);
                pedidoIDNew = em.merge(pedidoIDNew);
            }
            if (usuarioModificadorIDOld != null && !usuarioModificadorIDOld.equals(usuarioModificadorIDNew)) {
                usuarioModificadorIDOld.getHistorialpedidoCollection().remove(historialpedido);
                usuarioModificadorIDOld = em.merge(usuarioModificadorIDOld);
            }
            if (usuarioModificadorIDNew != null && !usuarioModificadorIDNew.equals(usuarioModificadorIDOld)) {
                usuarioModificadorIDNew.getHistorialpedidoCollection().add(historialpedido);
                usuarioModificadorIDNew = em.merge(usuarioModificadorIDNew);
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
                Integer id = historialpedido.getHistorialID();
                if (findHistorialpedido(id) == null) {
                    throw new NonexistentEntityException("The historialpedido with id " + id + " no longer exists.");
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
            Historialpedido historialpedido;
            try {
                historialpedido = em.getReference(Historialpedido.class, id);
                historialpedido.getHistorialID();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The historialpedido with id " + id + " no longer exists.", enfe);
            }
            Pedido pedidoID = historialpedido.getPedidoID();
            if (pedidoID != null) {
                pedidoID.getHistorialpedidoCollection().remove(historialpedido);
                pedidoID = em.merge(pedidoID);
            }
            Usuario usuarioModificadorID = historialpedido.getUsuarioModificadorID();
            if (usuarioModificadorID != null) {
                usuarioModificadorID.getHistorialpedidoCollection().remove(historialpedido);
                usuarioModificadorID = em.merge(usuarioModificadorID);
            }
            em.remove(historialpedido);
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

    public List<Historialpedido> findHistorialpedidoEntities() {
        return findHistorialpedidoEntities(true, -1, -1);
    }

    public List<Historialpedido> findHistorialpedidoEntities(int maxResults, int firstResult) {
        return findHistorialpedidoEntities(false, maxResults, firstResult);
    }

    private List<Historialpedido> findHistorialpedidoEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Historialpedido.class));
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

    public Historialpedido findHistorialpedido(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Historialpedido.class, id);
        } finally {
            em.close();
        }
    }

    public int getHistorialpedidoCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Historialpedido> rt = cq.from(Historialpedido.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
