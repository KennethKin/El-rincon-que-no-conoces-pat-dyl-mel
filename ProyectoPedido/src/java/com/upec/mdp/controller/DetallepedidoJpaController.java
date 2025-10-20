/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.upec.mdp.controller;

import com.upec.mdp.controller.exceptions.NonexistentEntityException;
import com.upec.mdp.controller.exceptions.RollbackFailureException;
import com.upec.mdp.model.Detallepedido;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import com.upec.mdp.model.Menu;
import com.upec.mdp.model.Pedido;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.transaction.UserTransaction;
import java.util.List;

/**
 *
 * @author Patrick
 */
public class DetallepedidoJpaController implements Serializable {

    public DetallepedidoJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Detallepedido detallepedido) throws RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Menu menuID = detallepedido.getMenuID();
            if (menuID != null) {
                menuID = em.getReference(menuID.getClass(), menuID.getMenuID());
                detallepedido.setMenuID(menuID);
            }
            Pedido pedidoID = detallepedido.getPedidoID();
            if (pedidoID != null) {
                pedidoID = em.getReference(pedidoID.getClass(), pedidoID.getPedidoID());
                detallepedido.setPedidoID(pedidoID);
            }
            em.persist(detallepedido);
            if (menuID != null) {
                menuID.getDetallepedidoCollection().add(detallepedido);
                menuID = em.merge(menuID);
            }
            if (pedidoID != null) {
                pedidoID.getDetallepedidoCollection().add(detallepedido);
                pedidoID = em.merge(pedidoID);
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

    public void edit(Detallepedido detallepedido) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Detallepedido persistentDetallepedido = em.find(Detallepedido.class, detallepedido.getDetallePedidoID());
            Menu menuIDOld = persistentDetallepedido.getMenuID();
            Menu menuIDNew = detallepedido.getMenuID();
            Pedido pedidoIDOld = persistentDetallepedido.getPedidoID();
            Pedido pedidoIDNew = detallepedido.getPedidoID();
            if (menuIDNew != null) {
                menuIDNew = em.getReference(menuIDNew.getClass(), menuIDNew.getMenuID());
                detallepedido.setMenuID(menuIDNew);
            }
            if (pedidoIDNew != null) {
                pedidoIDNew = em.getReference(pedidoIDNew.getClass(), pedidoIDNew.getPedidoID());
                detallepedido.setPedidoID(pedidoIDNew);
            }
            detallepedido = em.merge(detallepedido);
            if (menuIDOld != null && !menuIDOld.equals(menuIDNew)) {
                menuIDOld.getDetallepedidoCollection().remove(detallepedido);
                menuIDOld = em.merge(menuIDOld);
            }
            if (menuIDNew != null && !menuIDNew.equals(menuIDOld)) {
                menuIDNew.getDetallepedidoCollection().add(detallepedido);
                menuIDNew = em.merge(menuIDNew);
            }
            if (pedidoIDOld != null && !pedidoIDOld.equals(pedidoIDNew)) {
                pedidoIDOld.getDetallepedidoCollection().remove(detallepedido);
                pedidoIDOld = em.merge(pedidoIDOld);
            }
            if (pedidoIDNew != null && !pedidoIDNew.equals(pedidoIDOld)) {
                pedidoIDNew.getDetallepedidoCollection().add(detallepedido);
                pedidoIDNew = em.merge(pedidoIDNew);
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
                Integer id = detallepedido.getDetallePedidoID();
                if (findDetallepedido(id) == null) {
                    throw new NonexistentEntityException("The detallepedido with id " + id + " no longer exists.");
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
            Detallepedido detallepedido;
            try {
                detallepedido = em.getReference(Detallepedido.class, id);
                detallepedido.getDetallePedidoID();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The detallepedido with id " + id + " no longer exists.", enfe);
            }
            Menu menuID = detallepedido.getMenuID();
            if (menuID != null) {
                menuID.getDetallepedidoCollection().remove(detallepedido);
                menuID = em.merge(menuID);
            }
            Pedido pedidoID = detallepedido.getPedidoID();
            if (pedidoID != null) {
                pedidoID.getDetallepedidoCollection().remove(detallepedido);
                pedidoID = em.merge(pedidoID);
            }
            em.remove(detallepedido);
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

    public List<Detallepedido> findDetallepedidoEntities() {
        return findDetallepedidoEntities(true, -1, -1);
    }

    public List<Detallepedido> findDetallepedidoEntities(int maxResults, int firstResult) {
        return findDetallepedidoEntities(false, maxResults, firstResult);
    }

    private List<Detallepedido> findDetallepedidoEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Detallepedido.class));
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

    public Detallepedido findDetallepedido(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Detallepedido.class, id);
        } finally {
            em.close();
        }
    }

    public int getDetallepedidoCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Detallepedido> rt = cq.from(Detallepedido.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
