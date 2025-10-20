<%@page import="javax.naming.InitialContext"%>
<%@ page import="jakarta.persistence.*" %>
<%@ page import="com.upec.mdp.model.Usuario" %>
<%@ page import="jakarta.transaction.UserTransaction" %>
<%
    String rolUsuario = (String) session.getAttribute("rolUsuario");
    if (rolUsuario == null || !rolUsuario.equals("Administrador")) {
        response.sendRedirect("Login.jsp");
        return;
    }

    String idParam = request.getParameter("usuarioID");
    if (idParam != null) {
        int usuarioID = Integer.parseInt(idParam);
        EntityManagerFactory emf = null;
        EntityManager em = null;
        UserTransaction utx = null;

        try {
            // Obtener la transacción JTA y el EntityManager del contenedor
            emf = Persistence.createEntityManagerFactory("SistemaGestionMDPU");
            em = emf.createEntityManager();
            utx = (UserTransaction)new InitialContext().lookup("java:comp/UserTransaction");

            utx.begin();
            Usuario usuario = em.find(Usuario.class, usuarioID);

            if (usuario != null) {
                em.remove(em.merge(usuario));
                utx.commit();
                session.setAttribute("mensaje", "? Usuario eliminado correctamente.");
            } else {
                session.setAttribute("mensaje", "?? El usuario no existe.");
                utx.rollback();
            }

        } catch (Exception e) {
            try { if (utx != null) utx.rollback(); } catch (Exception ex) {}
            session.setAttribute("mensaje", "? Error al eliminar: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (em != null && em.isOpen()) em.close();
            if (emf != null && emf.isOpen()) emf.close();
        }
    }

    response.sendRedirect("tienda.jsp");
%>
