package com.upec.mdp.dao;

import com.upec.mdp.model.Menu;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class MenuDAO {

    private final EntityManagerFactory emf;

    public MenuDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public List<Menu> obtenerTodos() {
        EntityManager em = emf.createEntityManager();
        List<Menu> lista;
        try {
            TypedQuery<Menu> query = em.createQuery(
                    "SELECT m FROM Menu m WHERE m.estado = 'Disponible'", Menu.class);
            lista = query.getResultList();
        } finally {
            em.close();
        }
        return lista;
    }

    public Menu obtenerPorId(int menuID) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Menu.class, menuID);
        } finally {
            em.close();
        }
    }

    public void agregar(Menu menu) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(menu);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void actualizar(Menu menu) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(menu);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void eliminar(int menuID) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Menu menu = em.find(Menu.class, menuID);
            if (menu != null) {
                em.remove(menu);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}
