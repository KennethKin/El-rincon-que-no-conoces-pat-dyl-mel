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
import java.math.BigDecimal;

@WebServlet("/EditarMenuServlet")
public class EditarMenuServlet extends HttpServlet {

    @Override
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idStr = request.getParameter("id");
        String nombrePlato = request.getParameter("nombrePlato");
        String descripcion = request.getParameter("descripcion");
        String precioStr = request.getParameter("precio");
        String imagen = request.getParameter("imagen");
        String estado = request.getParameter("estado");

        if (idStr != null && !idStr.isEmpty()) {
            EntityManagerFactory emf = Persistence.createEntityManagerFactory("SistemaGestionMDPU");
            EntityManager em = emf.createEntityManager();

            try {
                int id = Integer.parseInt(idStr);
                BigDecimal precio = new BigDecimal(precioStr);

                // Con JTA no se debe usar em.getTransaction()
                Menu menu = em.find(Menu.class, id);
                if (menu != null) {
                    menu.setNombrePlato(nombrePlato);
                    menu.setDescripcion(descripcion);
                    menu.setPrecio(precio);
                    menu.setImagen(imagen);
                    menu.setEstado(estado);
                }

            } catch (Exception e) {
                e.printStackTrace();
                response.getWriter().println("Error al editar el plato: " + e.getMessage());
                return;
            } finally {
                if (em.isOpen()) em.close();
                if (emf.isOpen()) emf.close();
            }
        }

        // Redirige al listado de menú
        response.sendRedirect("menu.jsp");
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    // Redirige al menú si se intenta acceder vía GET
    response.sendRedirect("menu.jsp");
}
}
