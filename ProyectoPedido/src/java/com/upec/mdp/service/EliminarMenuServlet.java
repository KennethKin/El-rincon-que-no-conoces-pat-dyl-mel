package com.upec.mdp.service;

import com.upec.mdp.model.Menu;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/EliminarMenuServlet")
public class EliminarMenuServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idStr = request.getParameter("id");

        if (idStr != null && !idStr.isEmpty()) {
            EntityManagerFactory emf = Persistence.createEntityManagerFactory("SistemaGestionMDPU");
            EntityManager em = emf.createEntityManager();

            try {
                int id = Integer.parseInt(idStr);
                Menu menu = em.find(Menu.class, id);
                if (menu != null) {
                    em.remove(menu); // ❌ JTA requiere esto dentro de un contexto manejado
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                if (em.isOpen()) em.close();
                if (emf.isOpen()) emf.close();
            }
        }

        response.sendRedirect("menu.jsp");
    }
}
