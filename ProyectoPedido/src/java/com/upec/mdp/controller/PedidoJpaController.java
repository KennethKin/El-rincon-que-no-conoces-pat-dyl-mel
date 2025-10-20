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
import com.upec.mdp.model.Restaurante;
import com.upec.mdp.model.Usuario;
import com.upec.mdp.model.Historialpedido;
import java.util.ArrayList;
import java.util.Collection;
import com.upec.mdp.model.Factura;
import com.upec.mdp.model.Detallepedido;
import com.upec.mdp.model.Asignacionpedido;
import com.upec.mdp.model.Pedido;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.transaction.UserTransaction;
import java.util.List;

/**
 *
 * @author Patrick
 */
public class PedidoJpaController implements Serializable {

    public PedidoJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Pedido pedido) throws RollbackFailureException, Exception {
        if (pedido.getHistorialpedidoCollection() == null) {
            pedido.setHistorialpedidoCollection(new ArrayList<Historialpedido>());
        }
        if (pedido.getFacturaCollection() == null) {
            pedido.setFacturaCollection(new ArrayList<Factura>());
        }
        if (pedido.getDetallepedidoCollection() == null) {
            pedido.setDetallepedidoCollection(new ArrayList<Detallepedido>());
        }
        if (pedido.getAsignacionpedidoCollection() == null) {
            pedido.setAsignacionpedidoCollection(new ArrayList<Asignacionpedido>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Restaurante restauranteID = pedido.getRestauranteID();
            if (restauranteID != null) {
                restauranteID = em.getReference(restauranteID.getClass(), restauranteID.getRestauranteID());
                pedido.setRestauranteID(restauranteID);
            }
            Usuario usuarioID = pedido.getUsuarioID();
            if (usuarioID != null) {
                usuarioID = em.getReference(usuarioID.getClass(), usuarioID.getUsuarioID());
                pedido.setUsuarioID(usuarioID);
            }
            Collection<Historialpedido> attachedHistorialpedidoCollection = new ArrayList<Historialpedido>();
            for (Historialpedido historialpedidoCollectionHistorialpedidoToAttach : pedido.getHistorialpedidoCollection()) {
                historialpedidoCollectionHistorialpedidoToAttach = em.getReference(historialpedidoCollectionHistorialpedidoToAttach.getClass(), historialpedidoCollectionHistorialpedidoToAttach.getHistorialID());
                attachedHistorialpedidoCollection.add(historialpedidoCollectionHistorialpedidoToAttach);
            }
            pedido.setHistorialpedidoCollection(attachedHistorialpedidoCollection);
            Collection<Factura> attachedFacturaCollection = new ArrayList<Factura>();
            for (Factura facturaCollectionFacturaToAttach : pedido.getFacturaCollection()) {
                facturaCollectionFacturaToAttach = em.getReference(facturaCollectionFacturaToAttach.getClass(), facturaCollectionFacturaToAttach.getFacturaID());
                attachedFacturaCollection.add(facturaCollectionFacturaToAttach);
            }
            pedido.setFacturaCollection(attachedFacturaCollection);
            Collection<Detallepedido> attachedDetallepedidoCollection = new ArrayList<Detallepedido>();
            for (Detallepedido detallepedidoCollectionDetallepedidoToAttach : pedido.getDetallepedidoCollection()) {
                detallepedidoCollectionDetallepedidoToAttach = em.getReference(detallepedidoCollectionDetallepedidoToAttach.getClass(), detallepedidoCollectionDetallepedidoToAttach.getDetallePedidoID());
                attachedDetallepedidoCollection.add(detallepedidoCollectionDetallepedidoToAttach);
            }
            pedido.setDetallepedidoCollection(attachedDetallepedidoCollection);
            Collection<Asignacionpedido> attachedAsignacionpedidoCollection = new ArrayList<Asignacionpedido>();
            for (Asignacionpedido asignacionpedidoCollectionAsignacionpedidoToAttach : pedido.getAsignacionpedidoCollection()) {
                asignacionpedidoCollectionAsignacionpedidoToAttach = em.getReference(asignacionpedidoCollectionAsignacionpedidoToAttach.getClass(), asignacionpedidoCollectionAsignacionpedidoToAttach.getAsignacionID());
                attachedAsignacionpedidoCollection.add(asignacionpedidoCollectionAsignacionpedidoToAttach);
            }
            pedido.setAsignacionpedidoCollection(attachedAsignacionpedidoCollection);
            em.persist(pedido);
            if (restauranteID != null) {
                restauranteID.getPedidoCollection().add(pedido);
                restauranteID = em.merge(restauranteID);
            }
            if (usuarioID != null) {
                usuarioID.getPedidoCollection().add(pedido);
                usuarioID = em.merge(usuarioID);
            }
            for (Historialpedido historialpedidoCollectionHistorialpedido : pedido.getHistorialpedidoCollection()) {
                Pedido oldPedidoIDOfHistorialpedidoCollectionHistorialpedido = historialpedidoCollectionHistorialpedido.getPedidoID();
                historialpedidoCollectionHistorialpedido.setPedidoID(pedido);
                historialpedidoCollectionHistorialpedido = em.merge(historialpedidoCollectionHistorialpedido);
                if (oldPedidoIDOfHistorialpedidoCollectionHistorialpedido != null) {
                    oldPedidoIDOfHistorialpedidoCollectionHistorialpedido.getHistorialpedidoCollection().remove(historialpedidoCollectionHistorialpedido);
                    oldPedidoIDOfHistorialpedidoCollectionHistorialpedido = em.merge(oldPedidoIDOfHistorialpedidoCollectionHistorialpedido);
                }
            }
            for (Factura facturaCollectionFactura : pedido.getFacturaCollection()) {
                Pedido oldPedidoIDOfFacturaCollectionFactura = facturaCollectionFactura.getPedidoID();
                facturaCollectionFactura.setPedidoID(pedido);
                facturaCollectionFactura = em.merge(facturaCollectionFactura);
                if (oldPedidoIDOfFacturaCollectionFactura != null) {
                    oldPedidoIDOfFacturaCollectionFactura.getFacturaCollection().remove(facturaCollectionFactura);
                    oldPedidoIDOfFacturaCollectionFactura = em.merge(oldPedidoIDOfFacturaCollectionFactura);
                }
            }
            for (Detallepedido detallepedidoCollectionDetallepedido : pedido.getDetallepedidoCollection()) {
                Pedido oldPedidoIDOfDetallepedidoCollectionDetallepedido = detallepedidoCollectionDetallepedido.getPedidoID();
                detallepedidoCollectionDetallepedido.setPedidoID(pedido);
                detallepedidoCollectionDetallepedido = em.merge(detallepedidoCollectionDetallepedido);
                if (oldPedidoIDOfDetallepedidoCollectionDetallepedido != null) {
                    oldPedidoIDOfDetallepedidoCollectionDetallepedido.getDetallepedidoCollection().remove(detallepedidoCollectionDetallepedido);
                    oldPedidoIDOfDetallepedidoCollectionDetallepedido = em.merge(oldPedidoIDOfDetallepedidoCollectionDetallepedido);
                }
            }
            for (Asignacionpedido asignacionpedidoCollectionAsignacionpedido : pedido.getAsignacionpedidoCollection()) {
                Pedido oldPedidoIDOfAsignacionpedidoCollectionAsignacionpedido = asignacionpedidoCollectionAsignacionpedido.getPedidoID();
                asignacionpedidoCollectionAsignacionpedido.setPedidoID(pedido);
                asignacionpedidoCollectionAsignacionpedido = em.merge(asignacionpedidoCollectionAsignacionpedido);
                if (oldPedidoIDOfAsignacionpedidoCollectionAsignacionpedido != null) {
                    oldPedidoIDOfAsignacionpedidoCollectionAsignacionpedido.getAsignacionpedidoCollection().remove(asignacionpedidoCollectionAsignacionpedido);
                    oldPedidoIDOfAsignacionpedidoCollectionAsignacionpedido = em.merge(oldPedidoIDOfAsignacionpedidoCollectionAsignacionpedido);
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

    public void edit(Pedido pedido) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Pedido persistentPedido = em.find(Pedido.class, pedido.getPedidoID());
            Restaurante restauranteIDOld = persistentPedido.getRestauranteID();
            Restaurante restauranteIDNew = pedido.getRestauranteID();
            Usuario usuarioIDOld = persistentPedido.getUsuarioID();
            Usuario usuarioIDNew = pedido.getUsuarioID();
            Collection<Historialpedido> historialpedidoCollectionOld = persistentPedido.getHistorialpedidoCollection();
            Collection<Historialpedido> historialpedidoCollectionNew = pedido.getHistorialpedidoCollection();
            Collection<Factura> facturaCollectionOld = persistentPedido.getFacturaCollection();
            Collection<Factura> facturaCollectionNew = pedido.getFacturaCollection();
            Collection<Detallepedido> detallepedidoCollectionOld = persistentPedido.getDetallepedidoCollection();
            Collection<Detallepedido> detallepedidoCollectionNew = pedido.getDetallepedidoCollection();
            Collection<Asignacionpedido> asignacionpedidoCollectionOld = persistentPedido.getAsignacionpedidoCollection();
            Collection<Asignacionpedido> asignacionpedidoCollectionNew = pedido.getAsignacionpedidoCollection();
            if (restauranteIDNew != null) {
                restauranteIDNew = em.getReference(restauranteIDNew.getClass(), restauranteIDNew.getRestauranteID());
                pedido.setRestauranteID(restauranteIDNew);
            }
            if (usuarioIDNew != null) {
                usuarioIDNew = em.getReference(usuarioIDNew.getClass(), usuarioIDNew.getUsuarioID());
                pedido.setUsuarioID(usuarioIDNew);
            }
            Collection<Historialpedido> attachedHistorialpedidoCollectionNew = new ArrayList<Historialpedido>();
            for (Historialpedido historialpedidoCollectionNewHistorialpedidoToAttach : historialpedidoCollectionNew) {
                historialpedidoCollectionNewHistorialpedidoToAttach = em.getReference(historialpedidoCollectionNewHistorialpedidoToAttach.getClass(), historialpedidoCollectionNewHistorialpedidoToAttach.getHistorialID());
                attachedHistorialpedidoCollectionNew.add(historialpedidoCollectionNewHistorialpedidoToAttach);
            }
            historialpedidoCollectionNew = attachedHistorialpedidoCollectionNew;
            pedido.setHistorialpedidoCollection(historialpedidoCollectionNew);
            Collection<Factura> attachedFacturaCollectionNew = new ArrayList<Factura>();
            for (Factura facturaCollectionNewFacturaToAttach : facturaCollectionNew) {
                facturaCollectionNewFacturaToAttach = em.getReference(facturaCollectionNewFacturaToAttach.getClass(), facturaCollectionNewFacturaToAttach.getFacturaID());
                attachedFacturaCollectionNew.add(facturaCollectionNewFacturaToAttach);
            }
            facturaCollectionNew = attachedFacturaCollectionNew;
            pedido.setFacturaCollection(facturaCollectionNew);
            Collection<Detallepedido> attachedDetallepedidoCollectionNew = new ArrayList<Detallepedido>();
            for (Detallepedido detallepedidoCollectionNewDetallepedidoToAttach : detallepedidoCollectionNew) {
                detallepedidoCollectionNewDetallepedidoToAttach = em.getReference(detallepedidoCollectionNewDetallepedidoToAttach.getClass(), detallepedidoCollectionNewDetallepedidoToAttach.getDetallePedidoID());
                attachedDetallepedidoCollectionNew.add(detallepedidoCollectionNewDetallepedidoToAttach);
            }
            detallepedidoCollectionNew = attachedDetallepedidoCollectionNew;
            pedido.setDetallepedidoCollection(detallepedidoCollectionNew);
            Collection<Asignacionpedido> attachedAsignacionpedidoCollectionNew = new ArrayList<Asignacionpedido>();
            for (Asignacionpedido asignacionpedidoCollectionNewAsignacionpedidoToAttach : asignacionpedidoCollectionNew) {
                asignacionpedidoCollectionNewAsignacionpedidoToAttach = em.getReference(asignacionpedidoCollectionNewAsignacionpedidoToAttach.getClass(), asignacionpedidoCollectionNewAsignacionpedidoToAttach.getAsignacionID());
                attachedAsignacionpedidoCollectionNew.add(asignacionpedidoCollectionNewAsignacionpedidoToAttach);
            }
            asignacionpedidoCollectionNew = attachedAsignacionpedidoCollectionNew;
            pedido.setAsignacionpedidoCollection(asignacionpedidoCollectionNew);
            pedido = em.merge(pedido);
            if (restauranteIDOld != null && !restauranteIDOld.equals(restauranteIDNew)) {
                restauranteIDOld.getPedidoCollection().remove(pedido);
                restauranteIDOld = em.merge(restauranteIDOld);
            }
            if (restauranteIDNew != null && !restauranteIDNew.equals(restauranteIDOld)) {
                restauranteIDNew.getPedidoCollection().add(pedido);
                restauranteIDNew = em.merge(restauranteIDNew);
            }
            if (usuarioIDOld != null && !usuarioIDOld.equals(usuarioIDNew)) {
                usuarioIDOld.getPedidoCollection().remove(pedido);
                usuarioIDOld = em.merge(usuarioIDOld);
            }
            if (usuarioIDNew != null && !usuarioIDNew.equals(usuarioIDOld)) {
                usuarioIDNew.getPedidoCollection().add(pedido);
                usuarioIDNew = em.merge(usuarioIDNew);
            }
            for (Historialpedido historialpedidoCollectionOldHistorialpedido : historialpedidoCollectionOld) {
                if (!historialpedidoCollectionNew.contains(historialpedidoCollectionOldHistorialpedido)) {
                    historialpedidoCollectionOldHistorialpedido.setPedidoID(null);
                    historialpedidoCollectionOldHistorialpedido = em.merge(historialpedidoCollectionOldHistorialpedido);
                }
            }
            for (Historialpedido historialpedidoCollectionNewHistorialpedido : historialpedidoCollectionNew) {
                if (!historialpedidoCollectionOld.contains(historialpedidoCollectionNewHistorialpedido)) {
                    Pedido oldPedidoIDOfHistorialpedidoCollectionNewHistorialpedido = historialpedidoCollectionNewHistorialpedido.getPedidoID();
                    historialpedidoCollectionNewHistorialpedido.setPedidoID(pedido);
                    historialpedidoCollectionNewHistorialpedido = em.merge(historialpedidoCollectionNewHistorialpedido);
                    if (oldPedidoIDOfHistorialpedidoCollectionNewHistorialpedido != null && !oldPedidoIDOfHistorialpedidoCollectionNewHistorialpedido.equals(pedido)) {
                        oldPedidoIDOfHistorialpedidoCollectionNewHistorialpedido.getHistorialpedidoCollection().remove(historialpedidoCollectionNewHistorialpedido);
                        oldPedidoIDOfHistorialpedidoCollectionNewHistorialpedido = em.merge(oldPedidoIDOfHistorialpedidoCollectionNewHistorialpedido);
                    }
                }
            }
            for (Factura facturaCollectionOldFactura : facturaCollectionOld) {
                if (!facturaCollectionNew.contains(facturaCollectionOldFactura)) {
                    facturaCollectionOldFactura.setPedidoID(null);
                    facturaCollectionOldFactura = em.merge(facturaCollectionOldFactura);
                }
            }
            for (Factura facturaCollectionNewFactura : facturaCollectionNew) {
                if (!facturaCollectionOld.contains(facturaCollectionNewFactura)) {
                    Pedido oldPedidoIDOfFacturaCollectionNewFactura = facturaCollectionNewFactura.getPedidoID();
                    facturaCollectionNewFactura.setPedidoID(pedido);
                    facturaCollectionNewFactura = em.merge(facturaCollectionNewFactura);
                    if (oldPedidoIDOfFacturaCollectionNewFactura != null && !oldPedidoIDOfFacturaCollectionNewFactura.equals(pedido)) {
                        oldPedidoIDOfFacturaCollectionNewFactura.getFacturaCollection().remove(facturaCollectionNewFactura);
                        oldPedidoIDOfFacturaCollectionNewFactura = em.merge(oldPedidoIDOfFacturaCollectionNewFactura);
                    }
                }
            }
            for (Detallepedido detallepedidoCollectionOldDetallepedido : detallepedidoCollectionOld) {
                if (!detallepedidoCollectionNew.contains(detallepedidoCollectionOldDetallepedido)) {
                    detallepedidoCollectionOldDetallepedido.setPedidoID(null);
                    detallepedidoCollectionOldDetallepedido = em.merge(detallepedidoCollectionOldDetallepedido);
                }
            }
            for (Detallepedido detallepedidoCollectionNewDetallepedido : detallepedidoCollectionNew) {
                if (!detallepedidoCollectionOld.contains(detallepedidoCollectionNewDetallepedido)) {
                    Pedido oldPedidoIDOfDetallepedidoCollectionNewDetallepedido = detallepedidoCollectionNewDetallepedido.getPedidoID();
                    detallepedidoCollectionNewDetallepedido.setPedidoID(pedido);
                    detallepedidoCollectionNewDetallepedido = em.merge(detallepedidoCollectionNewDetallepedido);
                    if (oldPedidoIDOfDetallepedidoCollectionNewDetallepedido != null && !oldPedidoIDOfDetallepedidoCollectionNewDetallepedido.equals(pedido)) {
                        oldPedidoIDOfDetallepedidoCollectionNewDetallepedido.getDetallepedidoCollection().remove(detallepedidoCollectionNewDetallepedido);
                        oldPedidoIDOfDetallepedidoCollectionNewDetallepedido = em.merge(oldPedidoIDOfDetallepedidoCollectionNewDetallepedido);
                    }
                }
            }
            for (Asignacionpedido asignacionpedidoCollectionOldAsignacionpedido : asignacionpedidoCollectionOld) {
                if (!asignacionpedidoCollectionNew.contains(asignacionpedidoCollectionOldAsignacionpedido)) {
                    asignacionpedidoCollectionOldAsignacionpedido.setPedidoID(null);
                    asignacionpedidoCollectionOldAsignacionpedido = em.merge(asignacionpedidoCollectionOldAsignacionpedido);
                }
            }
            for (Asignacionpedido asignacionpedidoCollectionNewAsignacionpedido : asignacionpedidoCollectionNew) {
                if (!asignacionpedidoCollectionOld.contains(asignacionpedidoCollectionNewAsignacionpedido)) {
                    Pedido oldPedidoIDOfAsignacionpedidoCollectionNewAsignacionpedido = asignacionpedidoCollectionNewAsignacionpedido.getPedidoID();
                    asignacionpedidoCollectionNewAsignacionpedido.setPedidoID(pedido);
                    asignacionpedidoCollectionNewAsignacionpedido = em.merge(asignacionpedidoCollectionNewAsignacionpedido);
                    if (oldPedidoIDOfAsignacionpedidoCollectionNewAsignacionpedido != null && !oldPedidoIDOfAsignacionpedidoCollectionNewAsignacionpedido.equals(pedido)) {
                        oldPedidoIDOfAsignacionpedidoCollectionNewAsignacionpedido.getAsignacionpedidoCollection().remove(asignacionpedidoCollectionNewAsignacionpedido);
                        oldPedidoIDOfAsignacionpedidoCollectionNewAsignacionpedido = em.merge(oldPedidoIDOfAsignacionpedidoCollectionNewAsignacionpedido);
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
                Integer id = pedido.getPedidoID();
                if (findPedido(id) == null) {
                    throw new NonexistentEntityException("The pedido with id " + id + " no longer exists.");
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
            Pedido pedido;
            try {
                pedido = em.getReference(Pedido.class, id);
                pedido.getPedidoID();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The pedido with id " + id + " no longer exists.", enfe);
            }
            Restaurante restauranteID = pedido.getRestauranteID();
            if (restauranteID != null) {
                restauranteID.getPedidoCollection().remove(pedido);
                restauranteID = em.merge(restauranteID);
            }
            Usuario usuarioID = pedido.getUsuarioID();
            if (usuarioID != null) {
                usuarioID.getPedidoCollection().remove(pedido);
                usuarioID = em.merge(usuarioID);
            }
            Collection<Historialpedido> historialpedidoCollection = pedido.getHistorialpedidoCollection();
            for (Historialpedido historialpedidoCollectionHistorialpedido : historialpedidoCollection) {
                historialpedidoCollectionHistorialpedido.setPedidoID(null);
                historialpedidoCollectionHistorialpedido = em.merge(historialpedidoCollectionHistorialpedido);
            }
            Collection<Factura> facturaCollection = pedido.getFacturaCollection();
            for (Factura facturaCollectionFactura : facturaCollection) {
                facturaCollectionFactura.setPedidoID(null);
                facturaCollectionFactura = em.merge(facturaCollectionFactura);
            }
            Collection<Detallepedido> detallepedidoCollection = pedido.getDetallepedidoCollection();
            for (Detallepedido detallepedidoCollectionDetallepedido : detallepedidoCollection) {
                detallepedidoCollectionDetallepedido.setPedidoID(null);
                detallepedidoCollectionDetallepedido = em.merge(detallepedidoCollectionDetallepedido);
            }
            Collection<Asignacionpedido> asignacionpedidoCollection = pedido.getAsignacionpedidoCollection();
            for (Asignacionpedido asignacionpedidoCollectionAsignacionpedido : asignacionpedidoCollection) {
                asignacionpedidoCollectionAsignacionpedido.setPedidoID(null);
                asignacionpedidoCollectionAsignacionpedido = em.merge(asignacionpedidoCollectionAsignacionpedido);
            }
            em.remove(pedido);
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

    public List<Pedido> findPedidoEntities() {
        return findPedidoEntities(true, -1, -1);
    }

    public List<Pedido> findPedidoEntities(int maxResults, int firstResult) {
        return findPedidoEntities(false, maxResults, firstResult);
    }

    private List<Pedido> findPedidoEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Pedido.class));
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

    public Pedido findPedido(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Pedido.class, id);
        } finally {
            em.close();
        }
    }

    public int getPedidoCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Pedido> rt = cq.from(Pedido.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
