package com.upec.mdp.service;

import com.upec.mdp.dao.UsuarioDAO;
import com.upec.mdp.model.Usuario;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @EJB
    private UsuarioDAO usuarioDAO;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String mensaje = "";
        String tipoMensaje = "";

        try {
            if ("login".equals(action)) {
                String email = request.getParameter("email");
                String password = request.getParameter("password");

                List<Usuario> usuarios = usuarioDAO.findAll();

                Usuario user = usuarios.stream()
                        .filter(u -> email.equalsIgnoreCase(u.getCorreoElectronico())
                                && password.equals(u.getContraseña())
                                && "Activo".equals(u.getEstado()))
                        .findFirst()
                        .orElse(null);

                if (user != null) {
                    HttpSession session = request.getSession();
                    session.setAttribute("usuarioID", user.getUsuarioID());
                    session.setAttribute("nombreUsuario", user.getNombre());

                    // Manejo seguro del rol (puede ser null)
                    String rol = (user.getRolID() != null && user.getRolID().getNombreRol() != null)
                            ? user.getRolID().getNombreRol()
                            : "Cliente";
                    session.setAttribute("rolUsuario", rol);

                    response.sendRedirect("index.jsp");
                    return;
                } else {
                    mensaje = "Email o contraseña incorrectos o usuario inactivo.";
                    tipoMensaje = "error";
                }

            } else if ("register".equals(action)) {
                String nombre = request.getParameter("nombre");
                String email = request.getParameter("email");
                String password = request.getParameter("password");
                String confirmar = request.getParameter("confirmar");

                if (nombre.isEmpty() || email.isEmpty() || password.isEmpty() || confirmar.isEmpty()) {
                    mensaje = "Por favor completa todos los campos.";
                    tipoMensaje = "error";
                } else if (!password.equals(confirmar)) {
                    mensaje = "Las contraseñas no coinciden.";
                    tipoMensaje = "error";
                } else {
                    List<Usuario> usuarios = usuarioDAO.findAll();
                    boolean existe = usuarios.stream()
                            .anyMatch(u -> email.equalsIgnoreCase(u.getCorreoElectronico()));

                    if (existe) {
                        mensaje = "El correo ya está registrado.";
                        tipoMensaje = "error";
                    } else {
                        Usuario nuevo = new Usuario();
                        nuevo.setNombre(nombre);
                        nuevo.setCorreoElectronico(email);
                        nuevo.setContraseña(password);
                        nuevo.setEstado("Activo");
                        nuevo.setRolID(null); // 🔹 sin rol asignado por ahora

                        usuarioDAO.create(nuevo);

                        mensaje = "Usuario registrado correctamente. ¡Ya puedes iniciar sesión!";
                        tipoMensaje = "success";
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            mensaje = "Error al procesar la solicitud: " + e.getMessage();
            tipoMensaje = "error";
        }

        // Devolver el mensaje al JSP
        request.setAttribute("mensaje", mensaje);
        request.setAttribute("tipoMensaje", tipoMensaje);
        request.getRequestDispatcher("Login.jsp").forward(request, response);
    }
}
