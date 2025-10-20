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
import com.upec.mdp.model.Rol;
import com.upec.mdp.model.Cliente;
import java.util.ArrayList;
import java.util.Collection;
import com.upec.mdp.model.Historialpedido;
import com.upec.mdp.model.Factura;
import com.upec.mdp.model.Repartidor;
import com.upec.mdp.model.Restaurante;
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
public class UsuarioJpaController implements Serializable {

    public UsuarioJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Usuario usuario) throws RollbackFailureException, Exception {
        if (usuario.getClienteCollection() == null) {
            usuario.setClienteCollection(new ArrayList<Cliente>());
        }
        if (usuario.getHistorialpedidoCollection() == null) {
            usuario.setHistorialpedidoCollection(new ArrayList<Historialpedido>());
        }
        if (usuario.getFacturaCollection() == null) {
            usuario.setFacturaCollection(new ArrayList<Factura>());
        }
        if (usuario.getRepartidorCollection() == null) {
            usuario.setRepartidorCollection(new ArrayList<Repartidor>());
        }
        if (usuario.getRestauranteCollection() == null) {
            usuario.setRestauranteCollection(new ArrayList<Restaurante>());
        }
        if (usuario.getPedidoCollection() == null) {
            usuario.setPedidoCollection(new ArrayList<Pedido>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Rol rolID = usuario.getRolID();
            if (rolID != null) {
                rolID = em.getReference(rolID.getClass(), rolID.getRolID());
                usuario.setRolID(rolID);
            }
            Collection<Cliente> attachedClienteCollection = new ArrayList<Cliente>();
            for (Cliente clienteCollectionClienteToAttach : usuario.getClienteCollection()) {
                clienteCollectionClienteToAttach = em.getReference(clienteCollectionClienteToAttach.getClass(), clienteCollectionClienteToAttach.getClienteID());
                attachedClienteCollection.add(clienteCollectionClienteToAttach);
            }
            usuario.setClienteCollection(attachedClienteCollection);
            Collection<Historialpedido> attachedHistorialpedidoCollection = new ArrayList<Historialpedido>();
            for (Historialpedido historialpedidoCollectionHistorialpedidoToAttach : usuario.getHistorialpedidoCollection()) {
                historialpedidoCollectionHistorialpedidoToAttach = em.getReference(historialpedidoCollectionHistorialpedidoToAttach.getClass(), historialpedidoCollectionHistorialpedidoToAttach.getHistorialID());
                attachedHistorialpedidoCollection.add(historialpedidoCollectionHistorialpedidoToAttach);
            }
            usuario.setHistorialpedidoCollection(attachedHistorialpedidoCollection);
            Collection<Factura> attachedFacturaCollection = new ArrayList<Factura>();
            for (Factura facturaCollectionFacturaToAttach : usuario.getFacturaCollection()) {
                facturaCollectionFacturaToAttach = em.getReference(facturaCollectionFacturaToAttach.getClass(), facturaCollectionFacturaToAttach.getFacturaID());
                attachedFacturaCollection.add(facturaCollectionFacturaToAttach);
            }
            usuario.setFacturaCollection(attachedFacturaCollection);
            Collection<Repartidor> attachedRepartidorCollection = new ArrayList<Repartidor>();
            for (Repartidor repartidorCollectionRepartidorToAttach : usuario.getRepartidorCollection()) {
                repartidorCollectionRepartidorToAttach = em.getReference(repartidorCollectionRepartidorToAttach.getClass(), repartidorCollectionRepartidorToAttach.getRepartidorID());
                attachedRepartidorCollection.add(repartidorCollectionRepartidorToAttach);
            }
            usuario.setRepartidorCollection(attachedRepartidorCollection);
            Collection<Restaurante> attachedRestauranteCollection = new ArrayList<Restaurante>();
            for (Restaurante restauranteCollectionRestauranteToAttach : usuario.getRestauranteCollection()) {
                restauranteCollectionRestauranteToAttach = em.getReference(restauranteCollectionRestauranteToAttach.getClass(), restauranteCollectionRestauranteToAttach.getRestauranteID());
                attachedRestauranteCollection.add(restauranteCollectionRestauranteToAttach);
            }
            usuario.setRestauranteCollection(attachedRestauranteCollection);
            Collection<Pedido> attachedPedidoCollection = new ArrayList<Pedido>();
            for (Pedido pedidoCollectionPedidoToAttach : usuario.getPedidoCollection()) {
                pedidoCollectionPedidoToAttach = em.getReference(pedidoCollectionPedidoToAttach.getClass(), pedidoCollectionPedidoToAttach.getPedidoID());
                attachedPedidoCollection.add(pedidoCollectionPedidoToAttach);
            }
            usuario.setPedidoCollection(attachedPedidoCollection);
            em.persist(usuario);
            if (rolID != null) {
                rolID.getUsuarioCollection().add(usuario);
                rolID = em.merge(rolID);
            }
            for (Cliente clienteCollectionCliente : usuario.getClienteCollection()) {
                Usuario oldUsuarioIDOfClienteCollectionCliente = clienteCollectionCliente.getUsuarioID();
                clienteCollectionCliente.setUsuarioID(usuario);
                clienteCollectionCliente = em.merge(clienteCollectionCliente);
                if (oldUsuarioIDOfClienteCollectionCliente != null) {
                    oldUsuarioIDOfClienteCollectionCliente.getClienteCollection().remove(clienteCollectionCliente);
                    oldUsuarioIDOfClienteCollectionCliente = em.merge(oldUsuarioIDOfClienteCollectionCliente);
                }
            }
            for (Historialpedido historialpedidoCollectionHistorialpedido : usuario.getHistorialpedidoCollection()) {
                Usuario oldUsuarioModificadorIDOfHistorialpedidoCollectionHistorialpedido = historialpedidoCollectionHistorialpedido.getUsuarioModificadorID();
                historialpedidoCollectionHistorialpedido.setUsuarioModificadorID(usuario);
                historialpedidoCollectionHistorialpedido = em.merge(historialpedidoCollectionHistorialpedido);
                if (oldUsuarioModificadorIDOfHistorialpedidoCollectionHistorialpedido != null) {
                    oldUsuarioModificadorIDOfHistorialpedidoCollectionHistorialpedido.getHistorialpedidoCollection().remove(historialpedidoCollectionHistorialpedido);
                    oldUsuarioModificadorIDOfHistorialpedidoCollectionHistorialpedido = em.merge(oldUsuarioModificadorIDOfHistorialpedidoCollectionHistorialpedido);
                }
            }
            for (Factura facturaCollectionFactura : usuario.getFacturaCollection()) {
                Usuario oldUsuarioIDOfFacturaCollectionFactura = facturaCollectionFactura.getUsuarioID();
                facturaCollectionFactura.setUsuarioID(usuario);
                facturaCollectionFactura = em.merge(facturaCollectionFactura);
                if (oldUsuarioIDOfFacturaCollectionFactura != null) {
                    oldUsuarioIDOfFacturaCollectionFactura.getFacturaCollection().remove(facturaCollectionFactura);
                    oldUsuarioIDOfFacturaCollectionFactura = em.merge(oldUsuarioIDOfFacturaCollectionFactura);
                }
            }
            for (Repartidor repartidorCollectionRepartidor : usuario.getRepartidorCollection()) {
                Usuario oldUsuarioIDOfRepartidorCollectionRepartidor = repartidorCollectionRepartidor.getUsuarioID();
                repartidorCollectionRepartidor.setUsuarioID(usuario);
                repartidorCollectionRepartidor = em.merge(repartidorCollectionRepartidor);
                if (oldUsuarioIDOfRepartidorCollectionRepartidor != null) {
                    oldUsuarioIDOfRepartidorCollectionRepartidor.getRepartidorCollection().remove(repartidorCollectionRepartidor);
                    oldUsuarioIDOfRepartidorCollectionRepartidor = em.merge(oldUsuarioIDOfRepartidorCollectionRepartidor);
                }
            }
            for (Restaurante restauranteCollectionRestaurante : usuario.getRestauranteCollection()) {
                Usuario oldPropietarioIDOfRestauranteCollectionRestaurante = restauranteCollectionRestaurante.getPropietarioID();
                restauranteCollectionRestaurante.setPropietarioID(usuario);
                restauranteCollectionRestaurante = em.merge(restauranteCollectionRestaurante);
                if (oldPropietarioIDOfRestauranteCollectionRestaurante != null) {
                    oldPropietarioIDOfRestauranteCollectionRestaurante.getRestauranteCollection().remove(restauranteCollectionRestaurante);
                    oldPropietarioIDOfRestauranteCollectionRestaurante = em.merge(oldPropietarioIDOfRestauranteCollectionRestaurante);
                }
            }
            for (Pedido pedidoCollectionPedido : usuario.getPedidoCollection()) {
                Usuario oldUsuarioIDOfPedidoCollectionPedido = pedidoCollectionPedido.getUsuarioID();
                pedidoCollectionPedido.setUsuarioID(usuario);
                pedidoCollectionPedido = em.merge(pedidoCollectionPedido);
                if (oldUsuarioIDOfPedidoCollectionPedido != null) {
                    oldUsuarioIDOfPedidoCollectionPedido.getPedidoCollection().remove(pedidoCollectionPedido);
                    oldUsuarioIDOfPedidoCollectionPedido = em.merge(oldUsuarioIDOfPedidoCollectionPedido);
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

    public void edit(Usuario usuario) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Usuario persistentUsuario = em.find(Usuario.class, usuario.getUsuarioID());
            Rol rolIDOld = persistentUsuario.getRolID();
            Rol rolIDNew = usuario.getRolID();
            Collection<Cliente> clienteCollectionOld = persistentUsuario.getClienteCollection();
            Collection<Cliente> clienteCollectionNew = usuario.getClienteCollection();
            Collection<Historialpedido> historialpedidoCollectionOld = persistentUsuario.getHistorialpedidoCollection();
            Collection<Historialpedido> historialpedidoCollectionNew = usuario.getHistorialpedidoCollection();
            Collection<Factura> facturaCollectionOld = persistentUsuario.getFacturaCollection();
            Collection<Factura> facturaCollectionNew = usuario.getFacturaCollection();
            Collection<Repartidor> repartidorCollectionOld = persistentUsuario.getRepartidorCollection();
            Collection<Repartidor> repartidorCollectionNew = usuario.getRepartidorCollection();
            Collection<Restaurante> restauranteCollectionOld = persistentUsuario.getRestauranteCollection();
            Collection<Restaurante> restauranteCollectionNew = usuario.getRestauranteCollection();
            Collection<Pedido> pedidoCollectionOld = persistentUsuario.getPedidoCollection();
            Collection<Pedido> pedidoCollectionNew = usuario.getPedidoCollection();
            if (rolIDNew != null) {
                rolIDNew = em.getReference(rolIDNew.getClass(), rolIDNew.getRolID());
                usuario.setRolID(rolIDNew);
            }
            Collection<Cliente> attachedClienteCollectionNew = new ArrayList<Cliente>();
            for (Cliente clienteCollectionNewClienteToAttach : clienteCollectionNew) {
                clienteCollectionNewClienteToAttach = em.getReference(clienteCollectionNewClienteToAttach.getClass(), clienteCollectionNewClienteToAttach.getClienteID());
                attachedClienteCollectionNew.add(clienteCollectionNewClienteToAttach);
            }
            clienteCollectionNew = attachedClienteCollectionNew;
            usuario.setClienteCollection(clienteCollectionNew);
            Collection<Historialpedido> attachedHistorialpedidoCollectionNew = new ArrayList<Historialpedido>();
            for (Historialpedido historialpedidoCollectionNewHistorialpedidoToAttach : historialpedidoCollectionNew) {
                historialpedidoCollectionNewHistorialpedidoToAttach = em.getReference(historialpedidoCollectionNewHistorialpedidoToAttach.getClass(), historialpedidoCollectionNewHistorialpedidoToAttach.getHistorialID());
                attachedHistorialpedidoCollectionNew.add(historialpedidoCollectionNewHistorialpedidoToAttach);
            }
            historialpedidoCollectionNew = attachedHistorialpedidoCollectionNew;
            usuario.setHistorialpedidoCollection(historialpedidoCollectionNew);
            Collection<Factura> attachedFacturaCollectionNew = new ArrayList<Factura>();
            for (Factura facturaCollectionNewFacturaToAttach : facturaCollectionNew) {
                facturaCollectionNewFacturaToAttach = em.getReference(facturaCollectionNewFacturaToAttach.getClass(), facturaCollectionNewFacturaToAttach.getFacturaID());
                attachedFacturaCollectionNew.add(facturaCollectionNewFacturaToAttach);
            }
            facturaCollectionNew = attachedFacturaCollectionNew;
            usuario.setFacturaCollection(facturaCollectionNew);
            Collection<Repartidor> attachedRepartidorCollectionNew = new ArrayList<Repartidor>();
            for (Repartidor repartidorCollectionNewRepartidorToAttach : repartidorCollectionNew) {
                repartidorCollectionNewRepartidorToAttach = em.getReference(repartidorCollectionNewRepartidorToAttach.getClass(), repartidorCollectionNewRepartidorToAttach.getRepartidorID());
                attachedRepartidorCollectionNew.add(repartidorCollectionNewRepartidorToAttach);
            }
            repartidorCollectionNew = attachedRepartidorCollectionNew;
            usuario.setRepartidorCollection(repartidorCollectionNew);
            Collection<Restaurante> attachedRestauranteCollectionNew = new ArrayList<Restaurante>();
            for (Restaurante restauranteCollectionNewRestauranteToAttach : restauranteCollectionNew) {
                restauranteCollectionNewRestauranteToAttach = em.getReference(restauranteCollectionNewRestauranteToAttach.getClass(), restauranteCollectionNewRestauranteToAttach.getRestauranteID());
                attachedRestauranteCollectionNew.add(restauranteCollectionNewRestauranteToAttach);
            }
            restauranteCollectionNew = attachedRestauranteCollectionNew;
            usuario.setRestauranteCollection(restauranteCollectionNew);
            Collection<Pedido> attachedPedidoCollectionNew = new ArrayList<Pedido>();
            for (Pedido pedidoCollectionNewPedidoToAttach : pedidoCollectionNew) {
                pedidoCollectionNewPedidoToAttach = em.getReference(pedidoCollectionNewPedidoToAttach.getClass(), pedidoCollectionNewPedidoToAttach.getPedidoID());
                attachedPedidoCollectionNew.add(pedidoCollectionNewPedidoToAttach);
            }
            pedidoCollectionNew = attachedPedidoCollectionNew;
            usuario.setPedidoCollection(pedidoCollectionNew);
            usuario = em.merge(usuario);
            if (rolIDOld != null && !rolIDOld.equals(rolIDNew)) {
                rolIDOld.getUsuarioCollection().remove(usuario);
                rolIDOld = em.merge(rolIDOld);
            }
            if (rolIDNew != null && !rolIDNew.equals(rolIDOld)) {
                rolIDNew.getUsuarioCollection().add(usuario);
                rolIDNew = em.merge(rolIDNew);
            }
            for (Cliente clienteCollectionOldCliente : clienteCollectionOld) {
                if (!clienteCollectionNew.contains(clienteCollectionOldCliente)) {
                    clienteCollectionOldCliente.setUsuarioID(null);
                    clienteCollectionOldCliente = em.merge(clienteCollectionOldCliente);
                }
            }
            for (Cliente clienteCollectionNewCliente : clienteCollectionNew) {
                if (!clienteCollectionOld.contains(clienteCollectionNewCliente)) {
                    Usuario oldUsuarioIDOfClienteCollectionNewCliente = clienteCollectionNewCliente.getUsuarioID();
                    clienteCollectionNewCliente.setUsuarioID(usuario);
                    clienteCollectionNewCliente = em.merge(clienteCollectionNewCliente);
                    if (oldUsuarioIDOfClienteCollectionNewCliente != null && !oldUsuarioIDOfClienteCollectionNewCliente.equals(usuario)) {
                        oldUsuarioIDOfClienteCollectionNewCliente.getClienteCollection().remove(clienteCollectionNewCliente);
                        oldUsuarioIDOfClienteCollectionNewCliente = em.merge(oldUsuarioIDOfClienteCollectionNewCliente);
                    }
                }
            }
            for (Historialpedido historialpedidoCollectionOldHistorialpedido : historialpedidoCollectionOld) {
                if (!historialpedidoCollectionNew.contains(historialpedidoCollectionOldHistorialpedido)) {
                    historialpedidoCollectionOldHistorialpedido.setUsuarioModificadorID(null);
                    historialpedidoCollectionOldHistorialpedido = em.merge(historialpedidoCollectionOldHistorialpedido);
                }
            }
            for (Historialpedido historialpedidoCollectionNewHistorialpedido : historialpedidoCollectionNew) {
                if (!historialpedidoCollectionOld.contains(historialpedidoCollectionNewHistorialpedido)) {
                    Usuario oldUsuarioModificadorIDOfHistorialpedidoCollectionNewHistorialpedido = historialpedidoCollectionNewHistorialpedido.getUsuarioModificadorID();
                    historialpedidoCollectionNewHistorialpedido.setUsuarioModificadorID(usuario);
                    historialpedidoCollectionNewHistorialpedido = em.merge(historialpedidoCollectionNewHistorialpedido);
                    if (oldUsuarioModificadorIDOfHistorialpedidoCollectionNewHistorialpedido != null && !oldUsuarioModificadorIDOfHistorialpedidoCollectionNewHistorialpedido.equals(usuario)) {
                        oldUsuarioModificadorIDOfHistorialpedidoCollectionNewHistorialpedido.getHistorialpedidoCollection().remove(historialpedidoCollectionNewHistorialpedido);
                        oldUsuarioModificadorIDOfHistorialpedidoCollectionNewHistorialpedido = em.merge(oldUsuarioModificadorIDOfHistorialpedidoCollectionNewHistorialpedido);
                    }
                }
            }
            for (Factura facturaCollectionOldFactura : facturaCollectionOld) {
                if (!facturaCollectionNew.contains(facturaCollectionOldFactura)) {
                    facturaCollectionOldFactura.setUsuarioID(null);
                    facturaCollectionOldFactura = em.merge(facturaCollectionOldFactura);
                }
            }
            for (Factura facturaCollectionNewFactura : facturaCollectionNew) {
                if (!facturaCollectionOld.contains(facturaCollectionNewFactura)) {
                    Usuario oldUsuarioIDOfFacturaCollectionNewFactura = facturaCollectionNewFactura.getUsuarioID();
                    facturaCollectionNewFactura.setUsuarioID(usuario);
                    facturaCollectionNewFactura = em.merge(facturaCollectionNewFactura);
                    if (oldUsuarioIDOfFacturaCollectionNewFactura != null && !oldUsuarioIDOfFacturaCollectionNewFactura.equals(usuario)) {
                        oldUsuarioIDOfFacturaCollectionNewFactura.getFacturaCollection().remove(facturaCollectionNewFactura);
                        oldUsuarioIDOfFacturaCollectionNewFactura = em.merge(oldUsuarioIDOfFacturaCollectionNewFactura);
                    }
                }
            }
            for (Repartidor repartidorCollectionOldRepartidor : repartidorCollectionOld) {
                if (!repartidorCollectionNew.contains(repartidorCollectionOldRepartidor)) {
                    repartidorCollectionOldRepartidor.setUsuarioID(null);
                    repartidorCollectionOldRepartidor = em.merge(repartidorCollectionOldRepartidor);
                }
            }
            for (Repartidor repartidorCollectionNewRepartidor : repartidorCollectionNew) {
                if (!repartidorCollectionOld.contains(repartidorCollectionNewRepartidor)) {
                    Usuario oldUsuarioIDOfRepartidorCollectionNewRepartidor = repartidorCollectionNewRepartidor.getUsuarioID();
                    repartidorCollectionNewRepartidor.setUsuarioID(usuario);
                    repartidorCollectionNewRepartidor = em.merge(repartidorCollectionNewRepartidor);
                    if (oldUsuarioIDOfRepartidorCollectionNewRepartidor != null && !oldUsuarioIDOfRepartidorCollectionNewRepartidor.equals(usuario)) {
                        oldUsuarioIDOfRepartidorCollectionNewRepartidor.getRepartidorCollection().remove(repartidorCollectionNewRepartidor);
                        oldUsuarioIDOfRepartidorCollectionNewRepartidor = em.merge(oldUsuarioIDOfRepartidorCollectionNewRepartidor);
                    }
                }
            }
            for (Restaurante restauranteCollectionOldRestaurante : restauranteCollectionOld) {
                if (!restauranteCollectionNew.contains(restauranteCollectionOldRestaurante)) {
                    restauranteCollectionOldRestaurante.setPropietarioID(null);
                    restauranteCollectionOldRestaurante = em.merge(restauranteCollectionOldRestaurante);
                }
            }
            for (Restaurante restauranteCollectionNewRestaurante : restauranteCollectionNew) {
                if (!restauranteCollectionOld.contains(restauranteCollectionNewRestaurante)) {
                    Usuario oldPropietarioIDOfRestauranteCollectionNewRestaurante = restauranteCollectionNewRestaurante.getPropietarioID();
                    restauranteCollectionNewRestaurante.setPropietarioID(usuario);
                    restauranteCollectionNewRestaurante = em.merge(restauranteCollectionNewRestaurante);
                    if (oldPropietarioIDOfRestauranteCollectionNewRestaurante != null && !oldPropietarioIDOfRestauranteCollectionNewRestaurante.equals(usuario)) {
                        oldPropietarioIDOfRestauranteCollectionNewRestaurante.getRestauranteCollection().remove(restauranteCollectionNewRestaurante);
                        oldPropietarioIDOfRestauranteCollectionNewRestaurante = em.merge(oldPropietarioIDOfRestauranteCollectionNewRestaurante);
                    }
                }
            }
            for (Pedido pedidoCollectionOldPedido : pedidoCollectionOld) {
                if (!pedidoCollectionNew.contains(pedidoCollectionOldPedido)) {
                    pedidoCollectionOldPedido.setUsuarioID(null);
                    pedidoCollectionOldPedido = em.merge(pedidoCollectionOldPedido);
                }
            }
            for (Pedido pedidoCollectionNewPedido : pedidoCollectionNew) {
                if (!pedidoCollectionOld.contains(pedidoCollectionNewPedido)) {
                    Usuario oldUsuarioIDOfPedidoCollectionNewPedido = pedidoCollectionNewPedido.getUsuarioID();
                    pedidoCollectionNewPedido.setUsuarioID(usuario);
                    pedidoCollectionNewPedido = em.merge(pedidoCollectionNewPedido);
                    if (oldUsuarioIDOfPedidoCollectionNewPedido != null && !oldUsuarioIDOfPedidoCollectionNewPedido.equals(usuario)) {
                        oldUsuarioIDOfPedidoCollectionNewPedido.getPedidoCollection().remove(pedidoCollectionNewPedido);
                        oldUsuarioIDOfPedidoCollectionNewPedido = em.merge(oldUsuarioIDOfPedidoCollectionNewPedido);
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
                Integer id = usuario.getUsuarioID();
                if (findUsuario(id) == null) {
                    throw new NonexistentEntityException("The usuario with id " + id + " no longer exists.");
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
            Usuario usuario;
            try {
                usuario = em.getReference(Usuario.class, id);
                usuario.getUsuarioID();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The usuario with id " + id + " no longer exists.", enfe);
            }
            Rol rolID = usuario.getRolID();
            if (rolID != null) {
                rolID.getUsuarioCollection().remove(usuario);
                rolID = em.merge(rolID);
            }
            Collection<Cliente> clienteCollection = usuario.getClienteCollection();
            for (Cliente clienteCollectionCliente : clienteCollection) {
                clienteCollectionCliente.setUsuarioID(null);
                clienteCollectionCliente = em.merge(clienteCollectionCliente);
            }
            Collection<Historialpedido> historialpedidoCollection = usuario.getHistorialpedidoCollection();
            for (Historialpedido historialpedidoCollectionHistorialpedido : historialpedidoCollection) {
                historialpedidoCollectionHistorialpedido.setUsuarioModificadorID(null);
                historialpedidoCollectionHistorialpedido = em.merge(historialpedidoCollectionHistorialpedido);
            }
            Collection<Factura> facturaCollection = usuario.getFacturaCollection();
            for (Factura facturaCollectionFactura : facturaCollection) {
                facturaCollectionFactura.setUsuarioID(null);
                facturaCollectionFactura = em.merge(facturaCollectionFactura);
            }
            Collection<Repartidor> repartidorCollection = usuario.getRepartidorCollection();
            for (Repartidor repartidorCollectionRepartidor : repartidorCollection) {
                repartidorCollectionRepartidor.setUsuarioID(null);
                repartidorCollectionRepartidor = em.merge(repartidorCollectionRepartidor);
            }
            Collection<Restaurante> restauranteCollection = usuario.getRestauranteCollection();
            for (Restaurante restauranteCollectionRestaurante : restauranteCollection) {
                restauranteCollectionRestaurante.setPropietarioID(null);
                restauranteCollectionRestaurante = em.merge(restauranteCollectionRestaurante);
            }
            Collection<Pedido> pedidoCollection = usuario.getPedidoCollection();
            for (Pedido pedidoCollectionPedido : pedidoCollection) {
                pedidoCollectionPedido.setUsuarioID(null);
                pedidoCollectionPedido = em.merge(pedidoCollectionPedido);
            }
            em.remove(usuario);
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

    public List<Usuario> findUsuarioEntities() {
        return findUsuarioEntities(true, -1, -1);
    }

    public List<Usuario> findUsuarioEntities(int maxResults, int firstResult) {
        return findUsuarioEntities(false, maxResults, firstResult);
    }

    private List<Usuario> findUsuarioEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Usuario.class));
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

    public Usuario findUsuario(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Usuario.class, id);
        } finally {
            em.close();
        }
    }

    public int getUsuarioCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Usuario> rt = cq.from(Usuario.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
