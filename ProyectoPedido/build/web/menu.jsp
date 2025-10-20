<%@page contentType="text/html;charset=UTF-8" language="java"%>
<%@page import="java.util.List"%>
<%@page import="com.upec.mdp.model.Menu"%>
<%@page import="com.upec.mdp.model.Restaurante"%>
<%@page import="jakarta.persistence.EntityManager"%>
<%@page import="jakarta.persistence.EntityManagerFactory"%>
<%@page import="jakarta.persistence.Persistence"%>

<%
    // Sesión
    Integer usuarioID = (Integer) session.getAttribute("usuarioID");
    String nombreUsuario = (String) session.getAttribute("nombreUsuario");
    String rolUsuario = (String) session.getAttribute("rolUsuario");
    boolean sesionActiva = (usuarioID != null);

    // EntityManager
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("SistemaGestionMDPU");
    EntityManager em = emf.createEntityManager();

    // Obtener menús
    List<Menu> menus = em.createNamedQuery("Menu.findAll", Menu.class).getResultList();
    request.setAttribute("menus", menus);

    // Obtener restaurantes
    List<Restaurante> listaRestaurantes = em.createQuery("SELECT r FROM Restaurante r", Restaurante.class).getResultList();
    request.setAttribute("listaRestaurantes", listaRestaurantes);

    em.close();
    emf.close();
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Menú - FurrMeet EC</title>
        <style>

        /* --- Estilos copiados de tu index --- */
        body { font-family: 'Courier New', Courier, monospace; margin: 0; padding-top: 10%; background-color: white; }
        .navbar { position: fixed; top: 0; left: 0; width: 100%; display: flex; justify-content: space-between; align-items: center; background-color: #333; padding: 1%; z-index: 1000; }
        .navbar-left { display: flex; align-items: center; }
        .navbar-right { display: flex; align-items: center; gap: 15px; }
        .navbar a { padding: 1.5%; display: block; color: white; text-align: center; text-decoration: none; }
        .navbar a:hover { background-color: #ddd; color: black; }
        .logo { height: 70px; margin-right: 30px; }
        .user-info { color: white; padding: 10px 15px; background-color: rgba(255, 255, 255, 0.1); border-radius: 5px; font-size: 14px; }
        .user-info strong { color: #667eea; }
        .btn-logout { background-color: #dc3545; color: white; padding: 10px 20px; border: none; border-radius: 5px; cursor: pointer; font-family: 'Courier New', Courier, monospace; font-size: 14px; text-decoration: none; display: inline-block; transition: background-color 0.3s ease; }
        .btn-logout:hover { background-color: #c82333; }

        .welcome-banner { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; padding: 15px; text-align: center; margin-top: 80px; animation: slideDown 0.5s ease; }
        @keyframes slideDown { from { opacity: 0; transform: translateY(-20px); } to { opacity: 1; transform: translateY(0); } }

        .menu-section { max-width: 90%; margin: 2% auto; text-align: center; }
        .menu-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); gap: 20px; }
        .menu-item { border: 1px solid #ddd; border-radius: 10px; padding: 15px; background-color: #fafafa; box-shadow: 2px 2px 8px rgba(0,0,0,0.1); }
        .menu-item img { width: 100%; border-radius: 10px; }
        .menu-item h4 { margin: 10px 0 5px 0; color: #333; }
        .menu-item p { font-size: 14px; color: #666; }
        .edit-buttons button, .edit-buttons a { margin: 3px; padding: 5px 10px; font-size: 12px; border: none; border-radius: 5px; cursor: pointer; }
        .edit-buttons button { background-color: #007bff; color: white; }
        .edit-buttons form button { background-color: #dc3545; color: white; }
        .btn-add { margin: 20px auto; display: block; background-color: #28a745; color: white; border: none; padding: 10px 15px; border-radius: 5px; cursor: pointer; }

        .modal { display: none; position: fixed; z-index: 999; left: 0; top: 0; width: 100%; height: 100%; background-color: rgba(0,0,0,0.6); backdrop-filter: blur(4px); }
        .modal-content { background-color: #fff; border-radius: 25px; padding: 30px; width: 400px; margin: 100px auto; box-shadow: 0 10px 25px rgba(0,0,0,0.2); position: relative; }
        .modal-content h2 { text-align: center; margin-bottom: 20px; color: #333; }
        .cerrar { position: absolute; top: 15px; right: 20px; font-size: 25px; color: #888; cursor: pointer; transition: 0.3s; }
        .cerrar:hover { color: #ff3b3b; }
        .edit-form label { display: block; margin-top: 10px; color: #444; font-weight: 600; }
        .edit-form input, .edit-form textarea, .edit-form select { width: 100%; border: none; border-radius: 20px; padding: 10px 15px; margin-top: 5px; background: #f5f5f5; outline: none; transition: background 0.3s; }
        .edit-form input:focus, .edit-form textarea:focus, .edit-form select:focus { background: #e8f0fe; }
        .btn-guardar { display: block; margin: 20px auto 0; background: #4CAF50; color: white; border: none; border-radius: 25px; padding: 10px 25px; font-size: 16px; cursor: pointer; transition: 0.3s; }
        .btn-guardar:hover { background: #45a049; }

        .footer { background-color: #002147; color: white; text-align: center; padding: 20px; margin-top: 20px; }
        .footer a { color: white; margin: 0 10px; text-decoration: none; font-size: 24px; }
        .footer img { width: 30px; height: 30px; }
    </style>
</head>
<body>
    <!-- Navbar -->
    <div class="navbar">
        <div class="navbar-left">
            <img src="img/logo.png" alt="logo" class="logo">
            <a href="index.jsp">Inicio</a>
            <c:if test="<%= sesionActiva && "Administrador".equalsIgnoreCase(rolUsuario) %>">
                <a href="tienda.jsp">Registros</a>
                <a href="menu.jsp">Menú</a>
            </c:if>
            <c:if test="<%= sesionActiva && !"Administrador".equalsIgnoreCase(rolUsuario) %>">
                <a href="pedido.jsp">Pedido</a>
            </c:if>
            <c:if test="<%= !sesionActiva %>">
                <a href="Login.jsp">Login</a>
                <a href="menu.jsp">Menú</a>
            </c:if>
        </div>
        <div class="navbar-right">
            <c:if test="<%= sesionActiva %>">
                <div class="user-info">
                    👤 <strong><%= nombreUsuario %></strong> (<%= rolUsuario %>)
                </div>
                <a href="Logout.jsp" class="btn-logout">Cerrar Sesión</a>
            </c:if>
        </div>
    </div>

    <!-- Banner -->
    <c:if test="<%= sesionActiva %>">
        <div class="welcome-banner">
            <h2>&iexcl;Bienvenido/a, <%= nombreUsuario %>!</h2>
            <p>Estás conectado como <%= rolUsuario %></p>
        </div>
    </c:if>

    <!-- Menú -->
    <div class="menu-section">
        <h2>Menú Disponible</h2>
        <div class="menu-grid">
            <%
                for (Menu menu : menus) {
            %>
                <div class="menu-item">
                    <img src="img/<%= (menu.getImagen() == null || menu.getImagen().isEmpty()) ? "default.jpg" : menu.getImagen() %>" alt="<%= menu.getNombrePlato() %>">
                    <h4><%= menu.getNombrePlato() %></h4>
                    <p><%= menu.getDescripcion() %></p>
                    <p>Precio: $<%= menu.getPrecio() %></p>

                    <%
                        if ("Administrador".equalsIgnoreCase(rolUsuario)) {
                    %>
                        <div class="edit-buttons">
                            <a href="EditarMenuServlet?id=<%= menu.getMenuID() %>" class="btn-edit">Editar</a>
                            <a href="EliminarMenuServlet?id=<%= menu.getMenuID() %>" class="btn-delete">Eliminar</a>
                        </div>
                    <%
                        }
                    %>
                </div>
            <%
                }
            %>
        </div>

        <%
            if ("Administrador".equalsIgnoreCase(rolUsuario)) {
        %>
            <!-- Botón para agregar -->
            <button class="btn-add" onclick="document.getElementById('formularioModal').style.display='flex'">➕ Agregar Nuevo Plato</button>

            <!-- Modal Formulario -->
            <div id="formularioModal" style="display:none; position:fixed; top:0; left:0; width:100%; height:100%; background:rgba(0,0,0,0.6); justify-content:center; align-items:center;">
                <div style="background:white; padding:20px; border-radius:10px; width:400px; position:relative;">
                    <h3>Agregar Nuevo Plato</h3>
                    <form action="menu" method="post">
                        <label>Nombre del Plato:</label><br>
                        <input type="text" name="nombrePlato" required style="width:100%; margin-bottom:10px;"><br>
                        <label>Descripción:</label><br>
                        <textarea name="descripcion" required style="width:100%; margin-bottom:10px;"></textarea><br>
                        <label>Precio:</label><br>
                        <input type="number" step="0.01" name="precio" required style="width:100%; margin-bottom:10px;"><br>
                        <label>Imagen:</label><br>
                        <input type="text" name="imagen" style="margin-bottom:10px;"><br>
                        <label>Restaurante:</label>
                        <select name="restauranteID" required>
                            <option value="">Seleccione un restaurante</option>
                            <%
                                for (Restaurante r : listaRestaurantes) {
                            %>
                                <option value="<%= r.getRestauranteID() %>"><%= r.getNombre() %></option>
                            <%
                                }
                            %>
                        </select><br><br>
                        <label>Estado:</label>
                        <select name="estado" required>
                            <option value="Disponible">Disponible</option>
                            <option value="No disponible">No disponible</option>
                        </select><br><br>
                        <button type="submit" class="btn-add">Agregar</button>
                        <button type="button" class="btn-delete" onclick="document.getElementById('formularioModal').style.display='none'">Cancelar</button>
                    </form>
                </div>
            </div>
        <%
            }
        %>
    </div>

    <!-- Footer -->
    <div class="footer">
        <p>Síguenos en:</p>
        <a href="#"><img src="img/facebook-icon.png" alt="Facebook"></a>
        <a href="#"><img src="img/whatsapp-icon.png" alt="WhatsApp"></a>
        <a href="https://www.tiktok.com/@furrmeet_ec"><img src="img/tiktok-icon.png" alt="TikTok"></a>
        <p>Contacto: furrmeet@outlook.com</p>
    </div>
</body>
</html>
