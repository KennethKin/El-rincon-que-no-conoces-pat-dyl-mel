<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="jakarta.persistence.*"%>
<%@page import="com.upec.mdp.model.Usuario"%>

<%
    // PROTECCIÓN: Verificar si hay sesión activa
    String nombreUsuarioSesion = (String) session.getAttribute("nombreUsuario");
    String rolUsuario = (String) session.getAttribute("rolUsuario");
    Integer usuarioIDSesion = (Integer) session.getAttribute("usuarioID");
    
    // Si no hay sesión, redirigir al login
    if (nombreUsuarioSesion == null || usuarioIDSesion == null) {
        response.sendRedirect("Login.jsp");
        return;
    }
    
    // Si no es administrador, redirigir al dashboard
    if (rolUsuario == null || !rolUsuario.equals("Administrador")) {
        response.sendRedirect("index.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>FurrMeet EC - Consulta de Usuarios</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            font-family: 'Courier New', Courier, monospace;
            background-color: #f5f5f5;
            min-height: 100vh;
        }
        
        .navbar {
            background-color: #333;
            color: white;
            padding: 15px 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }
        
        .navbar-left {
            display: flex;
            align-items: center;
            gap: 30px;
        }
        
        .navbar-left h2 {
            font-size: 24px;
        }
        
        .navbar-links {
            display: flex;
            gap: 20px;
        }
        
        .navbar-links a {
            color: white;
            text-decoration: none;
            padding: 8px 15px;
            border-radius: 5px;
            transition: background-color 0.3s;
        }
        
        .navbar-links a:hover {
            background-color: #555;
        }
        
        .navbar-right {
            display: flex;
            align-items: center;
            gap: 20px;
        }
        
        .user-info {
            text-align: right;
        }
        
        .user-name {
            font-weight: bold;
            font-size: 16px;
        }
        
        .user-role {
            font-size: 12px;
            color: #ddd;
        }
        
        .btn-logout {
            background-color: #dc3545;
            color: white;
            border: none;
            padding: 10px 20px;
            border-radius: 5px;
            cursor: pointer;
            font-family: 'Courier New', Courier, monospace;
            font-size: 14px;
            transition: background-color 0.3s;
        }
        
        .btn-logout:hover {
            background-color: #c82333;
        }
        
        .container {
            max-width: 1200px;
            margin: 40px auto;
            padding: 0 20px;
        }
        
        .header {
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            margin-bottom: 30px;
            text-align: center;
        }
        
        .header h1 {
            font-size: 32px;
            color: #333;
            margin-bottom: 10px;
        }
        
        .header p {
            color: #666;
            font-size: 14px;
        }
        
        .table-container {
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            overflow-x: auto;
        }
        
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        
        table thead {
            background-color: #333;
            color: white;
        }
        
        table th, table td {
            padding: 15px;
            text-align: left;
            border: 1px solid #ddd;
        }
        
        table tbody tr:nth-child(even) {
            background-color: #f9f9f9;
        }
        
        table tbody tr:hover {
            background-color: #e3f2fd;
        }
        
        .no-data {
            text-align: center;
            padding: 40px;
            font-size: 18px;
            color: #555;
        }
        
        .error {
            background-color: #ffebee;
            color: #c62828;
            padding: 15px;
            border-radius: 5px;
            margin: 20px 0;
            border: 1px solid #ef9a9a;
        }
        
        .total {
            text-align: right;
            margin-top: 20px;
            font-weight: bold;
            font-size: 18px;
            color: #333;
        }
        
        .badge {
            display: inline-block;
            padding: 5px 12px;
            border-radius: 12px;
            font-size: 12px;
            font-weight: bold;
        }
        
        .badge-admin {
            background-color: #667eea;
            color: white;
        }
        
        .badge-cliente {
            background-color: #28a745;
            color: white;
        }
        
        .badge-activo {
            background-color: #28a745;
            color: white;
        }
        
        .badge-inactivo {
            background-color: #dc3545;
            color: white;
        }
    </style>
</head>
<body>
    <nav class="navbar">
        <div class="navbar-left">
            <h2>FurrMeet EC</h2>
            <div class="navbar-links">
                <a href="index.jsp">Inicio</a>
                <a href="tienda.jsp">Usuarios</a>
                <a href="gallery.jsp">Login</a>
            </div>
        </div>
        <div class="navbar-right">
            <div class="user-info">
                <div class="user-name"><%= nombreUsuarioSesion %></div>
                <div class="user-role"><%= rolUsuario %></div>
            </div>
            <form action="Logout.jsp" method="POST" style="margin: 0;">
                <button type="submit" class="btn-logout">Cerrar Sesión</button>
            </form>
        </div>
    </nav>

    <div class="container">
        <div class="header">
            <h1>Gestión de Usuarios</h1>
            <p>Panel de administración - Solo accesible para administradores</p>
        </div>

        <%
            EntityManagerFactory emf = null;
            EntityManager em = null;
            List<Usuario> usuarios = null;
            String error = null;
            
            try {
                emf = Persistence.createEntityManagerFactory("SistemaGestionMDPU");
                em = emf.createEntityManager();
                
                String jpql = "SELECT u FROM Usuario u ORDER BY u.usuarioID";
                TypedQuery<Usuario> query = em.createQuery(jpql, Usuario.class);
                usuarios = query.getResultList();
                
            } catch (Exception e) {
                error = "Error al consultar la base de datos: " + e.getMessage();
                e.printStackTrace();
            }
        %>

        <% if (error != null) { %>
            <div class="error">
                <strong>Error:</strong> <%= error %>
            </div>
        <% } else if (usuarios != null && !usuarios.isEmpty()) { %>
            
            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Nombre</th>
                            <th>Email</th>
                            <th>Rol</th>
                            <th>Estado</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for (Usuario usuario : usuarios) { 
                            String rolNombre = usuario.getRolID() != null && usuario.getRolID().getNombreRol() != null ? usuario.getRolID().getNombreRol() : "N/A";
                            String estado = usuario.getEstado() != null ? usuario.getEstado() : "N/A";
                        %>
                            <tr>
                                <td><%= usuario.getUsuarioID() %></td>
                                <td><%= usuario.getNombre() != null ? usuario.getNombre() : "N/A" %></td>
                                <td><%= usuario.getCorreoElectronico() != null ? usuario.getCorreoElectronico() : "N/A" %></td>
                                <td>
                                    <span class="badge <%= rolNombre.equals("Administrador") ? "badge-admin" : "badge-cliente" %>">
                                        <%= rolNombre %>
                                    </span>
                                </td>
                                <td>
                                    <span class="badge <%= estado.equals("Activo") ? "badge-activo" : "badge-inactivo" %>">
                                        <%= estado %>
                                    </span>
                                </td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
                
                <div class="total">
                    Total de usuarios: <%= usuarios.size() %>
                </div>
            </div>
            
        <% } else { %>
            <div class="no-data">
                No se encontraron usuarios registrados en la base de datos.
            </div>
        <% } %>

        <%
            if (em != null && em.isOpen()) {
                em.close();
            }
            if (emf != null && emf.isOpen()) {
                emf.close();
            }
        %>
    </div>
</body>
</html>