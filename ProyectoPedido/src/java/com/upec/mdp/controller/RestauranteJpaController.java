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
import com.upec.mdp.model.Pedido;
import java.util.ArrayList;
import java.util.Collection;
import com.upec.mdp.model.Menu;
import com.upec.mdp.model.Restaurante;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.transaction.UserTransaction;
import java.util.List;

/**
 *
 * @author Patrick
 */
public class RestauranteJpaController implements Serializable {

    public RestauranteJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Restaurante restaurante) throws RollbackFailureException, Exception {
        if (restaurante.getPedidoCollection() == null) {
            restaurante.setPedidoCollection(new ArrayList<Pedido>());
        }
        if (restaurante.getMenuCollection() == null) {
            restaurante.setMenuCollection(new ArrayList<Menu>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Usuario propietarioID = restaurante.getPropietarioID();
            if (propietarioID != null) {
                propietarioID = em.getReference(propietarioID.getClass(), propietarioID.getUsuarioID());
                restaurante.setPropietarioID(propietarioID);
            }
            Collection<Pedido> attachedPedidoCollection = new ArrayList<Pedido>();
            for (Pedido pedidoCollectionPedidoToAttach : restaurante.getPedidoCollection()) {
                pedidoCollectionPedidoToAttach = em.getReference(pedidoCollectionPedidoToAttach.getClass(), pedidoCollectionPedidoToAttach.getPedidoID());
                attachedPedidoCollection.add(pedidoCollectionPedidoToAttach);
            }
            restaurante.setPedidoCollection(attachedPedidoCollection);
            Collection<Menu> attachedMenuCollection = new ArrayList<Menu>();
            for (Menu menuCollectionMenuToAttach : restaurante.getMenuCollection()) {
                menuCollectionMenuToAttach = em.getReference(menuCollectionMenuToAttach.getClass(), menuCollectionMenuToAttach.getMenuID());
                attachedMenuCollection.add(menuCollectionMenuToAttach);
            }
            restaurante.setMenuCollection(attachedMenuCollection);
            em.persist(restaurante);
            if (propietarioID != null) {
                propietarioID.getRestauranteCollection().add(restaurante);
                propietarioID = em.merge(propietarioID);
            }
            for (Pedido pedidoCollectionPedido : restaurante.getPedidoCollection()) {
                Restaurante oldRestauranteIDOfPedidoCollectionPedido = pedidoCollectionPedido.getRestauranteID();
                pedidoCollectionPedido.setRestauranteID(restaurante);
                pedidoCollectionPedido = em.merge(pedidoCollectionPedido);
                if (oldRestauranteIDOfPedidoCollectionPedido != null) {
                    oldRestauranteIDOfPedidoCollectionPedido.getPedidoCollection().remove(pedidoCollectionPedido);
                    oldRestauranteIDOfPedidoCollectionPedido = em.merge(oldRestauranteIDOfPedidoCollectionPedido);
                }
            }
            for (Menu menuCollectionMenu : restaurante.getMenuCollection()) {
                Restaurante oldRestauranteIDOfMenuCollectionMenu = menuCollectionMenu.getRestauranteID();
                menuCollectionMenu.setRestauranteID(restaurante);
                menuCollectionMenu = em.merge(menuCollectionMenu);
                if (oldRestauranteIDOfMenuCollectionMenu != null) {
                    oldRestauranteIDOfMenuCollectionMenu.getMenuCollection().remove(menuCollectionMenu);
                    oldRestauranteIDOfMenuCollectionMenu = em.merge(oldRestauranteIDOfMenuCollectionMenu);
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

    public void edit(Restaurante restaurante) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Restaurante persistentRestaurante = em.find(Restaurante.class, restaurante.getRestauranteID());
            Usuario propietarioIDOld = persistentRestaurante.getPropietarioID();
            Usuario propietarioIDNew = restaurante.getPropietarioID();
            Collection<Pedido> pedidoCollectionOld = persistentRestaurante.getPedidoCollection();
            Collection<Pedido> pedidoCollectionNew = restaurante.getPedidoCollection();
            Collection<Menu> menuCollectionOld = persistentRestaurante.getMenuCollection();
            Collection<Menu> menuCollectionNew = restaurante.getMenuCollection();
            if (propietarioIDNew != null) {
                propietarioIDNew = em.getReference(propietarioIDNew.getClass(), propietarioIDNew.getUsuarioID());
                restaurante.setPropietarioID(propietarioIDNew);
            }
            Collection<Pedido> attachedPedidoCollectionNew = new ArrayList<Pedido>();
            for (Pedido pedidoCollectionNewPedidoToAttach : pedidoCollectionNew) {
                pedidoCollectionNewPedidoToAttach = em.getReference(pedidoCollectionNewPedidoToAttach.getClass(), pedidoCollectionNewPedidoToAttach.getPedidoID());
                attachedPedidoCollectionNew.add(pedidoCollectionNewPedidoToAttach);
            }
            pedidoCollectionNew = attachedPedidoCollectionNew;
            restaurante.setPedidoCollection(pedidoCollectionNew);
            Collection<Menu> attachedMenuCollectionNew = new ArrayList<Menu>();
            for (Menu menuCollectionNewMenuToAttach : menuCollectionNew) {
                menuCollectionNewMenuToAttach = em.getReference(menuCollectionNewMenuToAttach.getClass(), menuCollectionNewMenuToAttach.getMenuID());
                attachedMenuCollectionNew.add(menuCollectionNewMenuToAttach);
            }
            menuCollectionNew = attachedMenuCollectionNew;
            restaurante.setMenuCollection(menuCollectionNew);
            restaurante = em.merge(restaurante);
            if (propietarioIDOld != null && !propietarioIDOld.equals(propietarioIDNew)) {
                propietarioIDOld.getRestauranteCollection().remove(restaurante);
                propietarioIDOld = em.merge(propietarioIDOld);
            }
            if (propietarioIDNew != null && !propietarioIDNew.equals(propietarioIDOld)) {
                propietarioIDNew.getRestauranteCollection().add(restaurante);
                propietarioIDNew = em.merge(propietarioIDNew);
            }
            for (Pedido pedidoCollectionOldPedido : pedidoCollectionOld) {
                if (!pedidoCollectionNew.contains(pedidoCollectionOldPedido)) {
                    pedidoCollectionOldPedido.setRestauranteID(null);
                    pedidoCollectionOldPedido = em.merge(pedidoCollectionOldPedido);
                }
            }
            for (Pedido pedidoCollectionNewPedido : pedidoCollectionNew) {
                if (!pedidoCollectionOld.contains(pedidoCollectionNewPedido)) {
                    Restaurante oldRestauranteIDOfPedidoCollectionNewPedido = pedidoCollectionNewPedido.getRestauranteID();
                    pedidoCollectionNewPedido.setRestauranteID(restaurante);
                    pedidoCollectionNewPedido = em.merge(pedidoCollectionNewPedido);
                    if (oldRestauranteIDOfPedidoCollectionNewPedido != null && !oldRestauranteIDOfPedidoCollectionNewPedido.equals(restaurante)) {
                        oldRestauranteIDOfPedidoCollectionNewPedido.getPedidoCollection().remove(pedidoCollectionNewPedido);
                        oldRestauranteIDOfPedidoCollectionNewPedido = em.merge(oldRestauranteIDOfPedidoCollectionNewPedido);
                    }
                }
            }
            for (Menu menuCollectionOldMenu : menuCollectionOld) {
                if (!menuCollectionNew.contains(menuCollectionOldMenu)) {
                    menuCollectionOldMenu.setRestauranteID(null);
                    menuCollectionOldMenu = em.merge(menuCollectionOldMenu);
                }
            }
            for (Menu menuCollectionNewMenu : menuCollectionNew) {
                if (!menuCollectionOld.contains(menuCollectionNewMenu)) {
                    Restaurante oldRestauranteIDOfMenuCollectionNewMenu = menuCollectionNewMenu.getRestauranteID();
                    menuCollectionNewMenu.setRestauranteID(restaurante);
                    menuCollectionNewMenu = em.merge(menuCollectionNewMenu);
                    if (oldRestauranteIDOfMenuCollectionNewMenu != null && !oldRestauranteIDOfMenuCollectionNewMenu.equals(restaurante)) {
                        oldRestauranteIDOfMenuCollectionNewMenu.getMenuCollection().remove(menuCollectionNewMenu);
                        oldRestauranteIDOfMenuCollectionNewMenu = em.merge(oldRestauranteIDOfMenuCollectionNewMenu);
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
                Integer id = restaurante.getRestauranteID();
                if (findRestaurante(id) == null) {
                    throw new NonexistentEntityException("The restaurante with id " + id + " no longer exists.");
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
            Restaurante restaurante;
            try {
                restaurante = em.getReference(Restaurante.class, id);
                restaurante.getRestauranteID();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The restaurante with id " + id + " no longer exists.", enfe);
            }
            Usuario propietarioID = restaurante.getPropietarioID();
            if (propietarioID != null) {
                propietarioID.getRestauranteCollection().remove(restaurante);
                propietarioID = em.merge(propietarioID);
            }
            Collection<Pedido> pedidoCollection = restaurante.getPedidoCollection();
            for (Pedido pedidoCollectionPedido : pedidoCollection) {
                pedidoCollectionPedido.setRestauranteID(null);
                pedidoCollectionPedido = em.merge(pedidoCollectionPedido);
            }
            Collection<Menu> menuCollection = restaurante.getMenuCollection();
            for (Menu menuCollectionMenu : menuCollection) {
                menuCollectionMenu.setRestauranteID(null);
                menuCollectionMenu = em.merge(menuCollectionMenu);
            }
            em.remove(restaurante);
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

    public List<Restaurante> findRestauranteEntities() {
        return findRestauranteEntities(true, -1, -1);
    }

    public List<Restaurante> findRestauranteEntities(int maxResults, int firstResult) {
        return findRestauranteEntities(false, maxResults, firstResult);
    }

    private List<Restaurante> findRestauranteEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Restaurante.class));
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

    public Restaurante findRestaurante(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Restaurante.class, id);
        } finally {
            em.close();
        }
    }

    public int getRestauranteCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Restaurante> rt = cq.from(Restaurante.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
