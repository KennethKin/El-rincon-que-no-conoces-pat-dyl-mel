package com.upec.mdp.service;

import com.upec.mdp.controller.MenuJpaController;
import com.upec.mdp.controller.RestauranteJpaController;
import com.upec.mdp.model.Menu;
import com.upec.mdp.model.Restaurante;

import jakarta.annotation.Resource;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.transaction.UserTransaction;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@MultipartConfig
@WebServlet(name = "MenuServlet", urlPatterns = {"/menu"})
public class MenuServlet extends HttpServlet {

    @Resource
    private UserTransaction utx;

    private MenuJpaController menuController;
    private RestauranteJpaController restauranteController;
    private EntityManagerFactory emf;

    @Override
    public void init() throws ServletException {
        try {
            emf = Persistence.createEntityManagerFactory("SistemaGestionMDPU");
            menuController = new MenuJpaController(utx, emf);
            restauranteController = new RestauranteJpaController(utx, emf);
        } catch (Exception e) {
            throw new ServletException("Error al inicializar controladores JPA", e);
        }
    }

    // Mostrar la página con lista de menús y restaurantes
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List<Menu> menus = menuController.findMenuEntities();
            List<Restaurante> listaRestaurantes = restauranteController.findRestauranteEntities();

            request.setAttribute("menus", menus);
            request.setAttribute("listaRestaurantes", listaRestaurantes);

            request.getRequestDispatcher("menu.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException("Error al cargar menús o restaurantes", e);
        }
    }

    // Registrar un nuevo plato
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // Obtener los datos del formulario
            String nombrePlato = request.getParameter("nombrePlato");
            String descripcion = request.getParameter("descripcion");
            String precioStr = request.getParameter("precio");
            String imagen = request.getParameter("imagen");
            String estado = request.getParameter("estado");
            String restauranteIDStr = request.getParameter("restauranteID");

            if (nombrePlato == null || descripcion == null || precioStr == null || restauranteIDStr == null) {
                throw new ServletException("Datos incompletos para registrar el plato.");
            }

            BigDecimal precio = new BigDecimal(precioStr);
            int restauranteID = Integer.parseInt(restauranteIDStr);

            Restaurante restaurante = restauranteController.findRestaurante(restauranteID);

            if (restaurante == null) {
                throw new ServletException("El restaurante especificado no existe.");
            }

            // Crear el nuevo menú
            Menu nuevo = new Menu();
            nuevo.setNombrePlato(nombrePlato);
            nuevo.setDescripcion(descripcion);
            nuevo.setPrecio(precio);
            nuevo.setImagen(imagen);
            nuevo.setEstado(estado);
            nuevo.setRestauranteID(restaurante);

            menuController.create(nuevo);

            // ✅ Recargar la lista sin perder atributos (mejor que sendRedirect)
            List<Menu> menus = menuController.findMenuEntities();
            List<Restaurante> listaRestaurantes = restauranteController.findRestauranteEntities();
            request.setAttribute("menus", menus);
            request.setAttribute("listaRestaurantes", listaRestaurantes);

            request.setAttribute("mensajeExito", "Plato agregado correctamente.");
            request.getRequestDispatcher("menu.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException("Error al agregar nuevo plato: " + e.getMessage(), e);
        }
    }

    @Override
    public void destroy() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}
