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
import com.upec.mdp.model.Detallepedido;
import com.upec.mdp.model.Menu;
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
public class MenuJpaController implements Serializable {

    public MenuJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Menu menu) throws RollbackFailureException, Exception {
        if (menu.getDetallepedidoCollection() == null) {
            menu.setDetallepedidoCollection(new ArrayList<Detallepedido>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Restaurante restauranteID = menu.getRestauranteID();
            if (restauranteID != null) {
                restauranteID = em.getReference(restauranteID.getClass(), restauranteID.getRestauranteID());
                menu.setRestauranteID(restauranteID);
            }
            Collection<Detallepedido> attachedDetallepedidoCollection = new ArrayList<Detallepedido>();
            for (Detallepedido detallepedidoCollectionDetallepedidoToAttach : menu.getDetallepedidoCollection()) {
                detallepedidoCollectionDetallepedidoToAttach = em.getReference(detallepedidoCollectionDetallepedidoToAttach.getClass(), detallepedidoCollectionDetallepedidoToAttach.getDetallePedidoID());
                attachedDetallepedidoCollection.add(detallepedidoCollectionDetallepedidoToAttach);
            }
            menu.setDetallepedidoCollection(attachedDetallepedidoCollection);
            em.persist(menu);
            if (restauranteID != null) {
                restauranteID.getMenuCollection().add(menu);
                restauranteID = em.merge(restauranteID);
            }
            for (Detallepedido detallepedidoCollectionDetallepedido : menu.getDetallepedidoCollection()) {
                Menu oldMenuIDOfDetallepedidoCollectionDetallepedido = detallepedidoCollectionDetallepedido.getMenuID();
                detallepedidoCollectionDetallepedido.setMenuID(menu);
                detallepedidoCollectionDetallepedido = em.merge(detallepedidoCollectionDetallepedido);
                if (oldMenuIDOfDetallepedidoCollectionDetallepedido != null) {
                    oldMenuIDOfDetallepedidoCollectionDetallepedido.getDetallepedidoCollection().remove(detallepedidoCollectionDetallepedido);
                    oldMenuIDOfDetallepedidoCollectionDetallepedido = em.merge(oldMenuIDOfDetallepedidoCollectionDetallepedido);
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

    public void edit(Menu menu) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Menu persistentMenu = em.find(Menu.class, menu.getMenuID());
            Restaurante restauranteIDOld = persistentMenu.getRestauranteID();
            Restaurante restauranteIDNew = menu.getRestauranteID();
            Collection<Detallepedido> detallepedidoCollectionOld = persistentMenu.getDetallepedidoCollection();
            Collection<Detallepedido> detallepedidoCollectionNew = menu.getDetallepedidoCollection();
            if (restauranteIDNew != null) {
                restauranteIDNew = em.getReference(restauranteIDNew.getClass(), restauranteIDNew.getRestauranteID());
                menu.setRestauranteID(restauranteIDNew);
            }
            Collection<Detallepedido> attachedDetallepedidoCollectionNew = new ArrayList<Detallepedido>();
            for (Detallepedido detallepedidoCollectionNewDetallepedidoToAttach : detallepedidoCollectionNew) {
                detallepedidoCollectionNewDetallepedidoToAttach = em.getReference(detallepedidoCollectionNewDetallepedidoToAttach.getClass(), detallepedidoCollectionNewDetallepedidoToAttach.getDetallePedidoID());
                attachedDetallepedidoCollectionNew.add(detallepedidoCollectionNewDetallepedidoToAttach);
            }
            detallepedidoCollectionNew = attachedDetallepedidoCollectionNew;
            menu.setDetallepedidoCollection(detallepedidoCollectionNew);
            menu = em.merge(menu);
            if (restauranteIDOld != null && !restauranteIDOld.equals(restauranteIDNew)) {
                restauranteIDOld.getMenuCollection().remove(menu);
                restauranteIDOld = em.merge(restauranteIDOld);
            }
            if (restauranteIDNew != null && !restauranteIDNew.equals(restauranteIDOld)) {
                restauranteIDNew.getMenuCollection().add(menu);
                restauranteIDNew = em.merge(restauranteIDNew);
            }
            for (Detallepedido detallepedidoCollectionOldDetallepedido : detallepedidoCollectionOld) {
                if (!detallepedidoCollectionNew.contains(detallepedidoCollectionOldDetallepedido)) {
                    detallepedidoCollectionOldDetallepedido.setMenuID(null);
                    detallepedidoCollectionOldDetallepedido = em.merge(detallepedidoCollectionOldDetallepedido);
                }
            }
            for (Detallepedido detallepedidoCollectionNewDetallepedido : detallepedidoCollectionNew) {
                if (!detallepedidoCollectionOld.contains(detallepedidoCollectionNewDetallepedido)) {
                    Menu oldMenuIDOfDetallepedidoCollectionNewDetallepedido = detallepedidoCollectionNewDetallepedido.getMenuID();
                    detallepedidoCollectionNewDetallepedido.setMenuID(menu);
                    detallepedidoCollectionNewDetallepedido = em.merge(detallepedidoCollectionNewDetallepedido);
                    if (oldMenuIDOfDetallepedidoCollectionNewDetallepedido != null && !oldMenuIDOfDetallepedidoCollectionNewDetallepedido.equals(menu)) {
                        oldMenuIDOfDetallepedidoCollectionNewDetallepedido.getDetallepedidoCollection().remove(detallepedidoCollectionNewDetallepedido);
                        oldMenuIDOfDetallepedidoCollectionNewDetallepedido = em.merge(oldMenuIDOfDetallepedidoCollectionNewDetallepedido);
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
                Integer id = menu.getMenuID();
                if (findMenu(id) == null) {
                    throw new NonexistentEntityException("The menu with id " + id + " no longer exists.");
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
            Menu menu;
            try {
                menu = em.getReference(Menu.class, id);
                menu.getMenuID();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The menu with id " + id + " no longer exists.", enfe);
            }
            Restaurante restauranteID = menu.getRestauranteID();
            if (restauranteID != null) {
                restauranteID.getMenuCollection().remove(menu);
                restauranteID = em.merge(restauranteID);
            }
            Collection<Detallepedido> detallepedidoCollection = menu.getDetallepedidoCollection();
            for (Detallepedido detallepedidoCollectionDetallepedido : detallepedidoCollection) {
                detallepedidoCollectionDetallepedido.setMenuID(null);
                detallepedidoCollectionDetallepedido = em.merge(detallepedidoCollectionDetallepedido);
            }
            em.remove(menu);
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

    public List<Menu> findMenuEntities() {
        return findMenuEntities(true, -1, -1);
    }

    public List<Menu> findMenuEntities(int maxResults, int firstResult) {
        return findMenuEntities(false, maxResults, firstResult);
    }

    private List<Menu> findMenuEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Menu.class));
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

    public Menu findMenu(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Menu.class, id);
        } finally {
            em.close();
        }
    }

    public int getMenuCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Menu> rt = cq.from(Menu.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
