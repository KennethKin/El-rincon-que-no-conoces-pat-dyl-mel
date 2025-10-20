<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="jakarta.persistence.*"%>
<%@page import="com.upec.mdp.model.Usuario"%>

<%
    String mensaje = "";
    String tipoMensaje = "";
    
    // Verificar si viene del logout
    if (request.getParameter("logout") != null && request.getParameter("logout").equals("success")) {
        mensaje = "Sesión cerrada exitosamente";
        tipoMensaje = "success";
    }
    
    if (request.getMethod().equals("POST")) {
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        EntityManagerFactory emf = null;
        EntityManager em = null;
        
        try {
            emf = Persistence.createEntityManagerFactory("SistemaGestionMDPU");
            em = emf.createEntityManager();
            
            // Buscar usuario por email y contraseña
            String jpql = "SELECT u FROM Usuario u WHERE u.correoElectronico = :email AND u.contraseña = :password AND u.estado = 'Activo'";
            TypedQuery<Usuario> query = em.createQuery(jpql, Usuario.class);
            query.setParameter("email", email);
            query.setParameter("password", password);
            
            try {
                Usuario usuario = query.getSingleResult();
                
                // Login exitoso - guardar en sesión
                session.setAttribute("usuarioID", usuario.getUsuarioID());
                session.setAttribute("nombreUsuario", usuario.getNombre());
                session.setAttribute("rolUsuario", usuario.getRolID().getNombreRol());
                
                // Redirigir a index.jsp (Dashboard) para todos los usuarios
                response.sendRedirect("index.jsp");
                return;
                
            } catch (NoResultException e) {
                mensaje = "Email o contraseña incorrectos";
                tipoMensaje = "error";
            }
            
        } catch (Exception e) {
            mensaje = "Error al conectar con la base de datos";
            tipoMensaje = "error";
            e.printStackTrace();
        } finally {
            if (em != null && em.isOpen()) em.close();
            if (emf != null && emf.isOpen()) emf.close();
        }
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>FurrMeet EC - Login</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            font-family: 'Courier New', Courier, monospace;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
        }
        
        .login-container {
            background: white;
            border-radius: 20px;
            box-shadow: 0 20px 60px rgba(0,0,0,0.3);
            overflow: hidden;
            max-width: 400px;
            width: 100%;
            animation: fadeIn 0.5s ease-in;
        }
        
        @keyframes fadeIn {
            from {
                opacity: 0;
                transform: translateY(-20px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }
        
        .login-header {
            background: #333;
            color: white;
            padding: 30px;
            text-align: center;
        }
        
        .login-header h1 {
            font-size: 28px;
            margin-bottom: 10px;
        }
        
        .login-header p {
            font-size: 14px;
            opacity: 0.8;
        }
        
        .login-form {
            padding: 40px;
        }
        
        .form-group {
            margin-bottom: 25px;
        }
        
        .form-group label {
            display: block;
            margin-bottom: 8px;
            color: #333;
            font-weight: bold;
            font-size: 14px;
        }
        
        .form-group input {
            width: 100%;
            padding: 12px 15px;
            border: 2px solid #e0e0e0;
            border-radius: 8px;
            font-size: 14px;
            transition: all 0.3s ease;
            font-family: 'Courier New', Courier, monospace;
        }
        
        .form-group input:focus {
            outline: none;
            border-color: #667eea;
            box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
        }
        
        .btn-login {
            width: 100%;
            padding: 14px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 16px;
            font-weight: bold;
            cursor: pointer;
            transition: transform 0.2s ease;
            font-family: 'Courier New', Courier, monospace;
        }
        
        .btn-login:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(102, 126, 234, 0.4);
        }
        
        .btn-login:active {
            transform: translateY(0);
        }
        
        .mensaje {
            padding: 12px;
            border-radius: 8px;
            margin-bottom: 20px;
            text-align: center;
            font-size: 14px;
            animation: slideDown 0.3s ease;
        }
        
        @keyframes slideDown {
            from {
                opacity: 0;
                transform: translateY(-10px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }
        
        .mensaje.error {
            background-color: #ffebee;
            color: #c62828;
            border: 1px solid #ef9a9a;
        }
        
        .mensaje.success {
            background-color: #e8f5e9;
            color: #2e7d32;
            border: 1px solid #81c784;
        }
        
        .login-footer {
            text-align: center;
            padding: 20px;
            background-color: #f5f5f5;
            font-size: 12px;
            color: #666;
        }
        
        .back-link {
            display: inline-block;
            margin-top: 15px;
            color: #667eea;
            text-decoration: none;
            font-size: 14px;
        }
        
        .back-link:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <div class="login-container">
        <div class="login-header">
            <h1>🐾 FurrMeet EC</h1>
            <p>Inicia sesión en tu cuenta</p>
        </div>
        
        <form class="login-form" method="POST" action="Login.jsp">
            <% if (!mensaje.isEmpty()) { %>
                <div class="mensaje <%= tipoMensaje %>">
                    <%= mensaje %>
                </div>
            <% } %>
            
            <div class="form-group">
                <label for="email">Correo Electrónico</label>
                <input 
                    type="email" 
                    id="email" 
                    name="email" 
                    placeholder="tu@email.com" 
                    required
                    value="<%= request.getParameter("email") != null ? request.getParameter("email") : "" %>"
                >
            </div>
            
            <div class="form-group">
                <label for="password">Contraseña</label>
                <input 
                    type="password" 
                    id="password" 
                    name="password" 
                    placeholder="••••••••" 
                    required
                >
            </div>
            
            <button type="submit" class="btn-login">
                Iniciar Sesión
            </button>
            
            <a href="index.html" class="back-link">← Volver al inicio</a>
        </form>
        
        <div class="login-footer">
            <p>© 2024 FurrMeet EC - Todos los derechos reservados</p>
        </div>
    </div>
</body>
</html>