/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.upec.mdp.controller;

import com.upec.mdp.controller.exceptions.NonexistentEntityException;
import com.upec.mdp.controller.exceptions.RollbackFailureException;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import com.upec.mdp.model.Usuario;
import com.upec.mdp.model.Asignacionpedido;
import com.upec.mdp.model.Repartidor;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.transaction.UserTransaction;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 *
 * @author Patrick
 */
public class RepartidorJpaController implements Serializable {

    public RepartidorJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Repartidor repartidor) throws RollbackFailureException, Exception {
        if (repartidor.getAsignacionpedidoCollection() == null) {
            repartidor.setAsignacionpedidoCollection(new ArrayList<Asignacionpedido>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Usuario usuarioID = repartidor.getUsuarioID();
            if (usuarioID != null) {
                usuarioID = em.getReference(usuarioID.getClass(), usuarioID.getUsuarioID());
                repartidor.setUsuarioID(usuarioID);
            }
            Collection<Asignacionpedido> attachedAsignacionpedidoCollection = new ArrayList<Asignacionpedido>();
            for (Asignacionpedido asignacionpedidoCollectionAsignacionpedidoToAttach : repartidor.getAsignacionpedidoCollection()) {
                asignacionpedidoCollectionAsignacionpedidoToAttach = em.getReference(asignacionpedidoCollectionAsignacionpedidoToAttach.getClass(), asignacionpedidoCollectionAsignacionpedidoToAttach.getAsignacionID());
                attachedAsignacionpedidoCollection.add(asignacionpedidoCollectionAsignacionpedidoToAttach);
            }
            repartidor.setAsignacionpedidoCollection(attachedAsignacionpedidoCollection);
            em.persist(repartidor);
            if (usuarioID != null) {
                usuarioID.getRepartidorCollection().add(repartidor);
                usuarioID = em.merge(usuarioID);
            }
            for (Asignacionpedido asignacionpedidoCollectionAsignacionpedido : repartidor.getAsignacionpedidoCollection()) {
                Repartidor oldRepartidorIDOfAsignacionpedidoCollectionAsignacionpedido = asignacionpedidoCollectionAsignacionpedido.getRepartidorID();
                asignacionpedidoCollectionAsignacionpedido.setRepartidorID(repartidor);
                asignacionpedidoCollectionAsignacionpedido = em.merge(asignacionpedidoCollectionAsignacionpedido);
                if (oldRepartidorIDOfAsignacionpedidoCollectionAsignacionpedido != null) {
                    oldRepartidorIDOfAsignacionpedidoCollectionAsignacionpedido.getAsignacionpedidoCollection().remove(asignacionpedidoCollectionAsignacionpedido);
                    oldRepartidorIDOfAsignacionpedidoCollectionAsignacionpedido = em.merge(oldRepartidorIDOfAsignacionpedidoCollectionAsignacionpedido);
                }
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

    public void edit(Repartidor repartidor) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Repartidor persistentRepartidor = em.find(Repartidor.class, repartidor.getRepartidorID());
            Usuario usuarioIDOld = persistentRepartidor.getUsuarioID();
            Usuario usuarioIDNew = repartidor.getUsuarioID();
            Collection<Asignacionpedido> asignacionpedidoCollectionOld = persistentRepartidor.getAsignacionpedidoCollection();
            Collection<Asignacionpedido> asignacionpedidoCollectionNew = repartidor.getAsignacionpedidoCollection();
            if (usuarioIDNew != null) {
                usuarioIDNew = em.getReference(usuarioIDNew.getClass(), usuarioIDNew.getUsuarioID());
                repartidor.setUsuarioID(usuarioIDNew);
            }
            Collection<Asignacionpedido> attachedAsignacionpedidoCollectionNew = new ArrayList<Asignacionpedido>();
            for (Asignacionpedido asignacionpedidoCollectionNewAsignacionpedidoToAttach : asignacionpedidoCollectionNew) {
                asignacionpedidoCollectionNewAsignacionpedidoToAttach = em.getReference(asignacionpedidoCollectionNewAsignacionpedidoToAttach.getClass(), asignacionpedidoCollectionNewAsignacionpedidoToAttach.getAsignacionID());
                attachedAsignacionpedidoCollectionNew.add(asignacionpedidoCollectionNewAsignacionpedidoToAttach);
            }
            asignacionpedidoCollectionNew = attachedAsignacionpedidoCollectionNew;
            repartidor.setAsignacionpedidoCollection(asignacionpedidoCollectionNew);
            repartidor = em.merge(repartidor);
            if (usuarioIDOld != null && !usuarioIDOld.equals(usuarioIDNew)) {
                usuarioIDOld.getRepartidorCollection().remove(repartidor);
                usuarioIDOld = em.merge(usuarioIDOld);
            }
            if (usuarioIDNew != null && !usuarioIDNew.equals(usuarioIDOld)) {
                usuarioIDNew.getRepartidorCollection().add(repartidor);
                usuarioIDNew = em.merge(usuarioIDNew);
            }
            for (Asignacionpedido asignacionpedidoCollectionOldAsignacionpedido : asignacionpedidoCollectionOld) {
                if (!asignacionpedidoCollectionNew.contains(asignacionpedidoCollectionOldAsignacionpedido)) {
                    asignacionpedidoCollectionOldAsignacionpedido.setRepartidorID(null);
                    asignacionpedidoCollectionOldAsignacionpedido = em.merge(asignacionpedidoCollectionOldAsignacionpedido);
                }
            }
            for (Asignacionpedido asignacionpedidoCollectionNewAsignacionpedido : asignacionpedidoCollectionNew) {
                if (!asignacionpedidoCollectionOld.contains(asignacionpedidoCollectionNewAsignacionpedido)) {
                    Repartidor oldRepartidorIDOfAsignacionpedidoCollectionNewAsignacionpedido = asignacionpedidoCollectionNewAsignacionpedido.getRepartidorID();
                    asignacionpedidoCollectionNewAsignacionpedido.setRepartidorID(repartidor);
                    asignacionpedidoCollectionNewAsignacionpedido = em.merge(asignacionpedidoCollectionNewAsignacionpedido);
                    if (oldRepartidorIDOfAsignacionpedidoCollectionNewAsignacionpedido != null && !oldRepartidorIDOfAsignacionpedidoCollectionNewAsignacionpedido.equals(repartidor)) {
                        oldRepartidorIDOfAsignacionpedidoCollectionNewAsignacionpedido.getAsignacionpedidoCollection().remove(asignacionpedidoCollectionNewAsignacionpedido);
                        oldRepartidorIDOfAsignacionpedidoCollectionNewAsignacionpedido = em.merge(oldRepartidorIDOfAsignacionpedidoCollectionNewAsignacionpedido);
                    }
                }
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
                Integer id = repartidor.getRepartidorID();
                if (findRepartidor(id) == null) {
                    throw new NonexistentEntityException("The repartidor with id " + id + " no longer exists.");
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
            Repartidor repartidor;
            try {
                repartidor = em.getReference(Repartidor.class, id);
                repartidor.getRepartidorID();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The repartidor with id " + id + " no longer exists.", enfe);
            }
            Usuario usuarioID = repartidor.getUsuarioID();
            if (usuarioID != null) {
                usuarioID.getRepartidorCollection().remove(repartidor);
                usuarioID = em.merge(usuarioID);
            }
            Collection<Asignacionpedido> asignacionpedidoCollection = repartidor.getAsignacionpedidoCollection();
            for (Asignacionpedido asignacionpedidoCollectionAsignacionpedido : asignacionpedidoCollection) {
                asignacionpedidoCollectionAsignacionpedido.setRepartidorID(null);
                asignacionpedidoCollectionAsignacionpedido = em.merge(asignacionpedidoCollectionAsignacionpedido);
            }
            em.remove(repartidor);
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

    public List<Repartidor> findRepartidorEntities() {
        return findRepartidorEntities(true, -1, -1);
    }

    public List<Repartidor> findRepartidorEntities(int maxResults, int firstResult) {
        return findRepartidorEntities(false, maxResults, firstResult);
    }

    private List<Repartidor> findRepartidorEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Repartidor.class));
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

    public Repartidor findRepartidor(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Repartidor.class, id);
        } finally {
            em.close();
        }
    }

    public int getRepartidorCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Repartidor> rt = cq.from(Repartidor.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
