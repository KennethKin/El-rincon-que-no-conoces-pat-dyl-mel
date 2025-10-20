<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    String mensaje = (String) request.getAttribute("mensaje");
    String tipoMensaje = (String) request.getAttribute("tipoMensaje");
    if (mensaje == null) mensaje = "";
    if (tipoMensaje == null) tipoMensaje = "";
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>El Rincón que No Conoces - Login / Registro</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body {
            font-family: 'Courier New', Courier, monospace;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
        }
        .container {
            background: white;
            border-radius: 20px;
            box-shadow: 0 20px 60px rgba(0,0,0,0.3);
            overflow: hidden;
            max-width: 420px;
            width: 100%;
            animation: fadeIn 0.5s ease-in;
        }
        @keyframes fadeIn { from {opacity: 0;transform: translateY(-20px);} to {opacity: 1;transform: translateY(0);} }
        .header { background: #333; color: white; padding: 25px; text-align: center; }
        .header h1 { font-size: 26px; margin-bottom: 8px; }
        .form { padding: 35px; }
        .form-group { margin-bottom: 20px; }
        .form-group label { display: block; margin-bottom: 6px; color: #333; font-weight: bold; font-size: 14px; }
        .form-group input {
            width: 100%; padding: 10px 12px; border: 2px solid #e0e0e0;
            border-radius: 8px; font-size: 14px; transition: all 0.3s ease;
        }
        .form-group input:focus { border-color: #667eea; box-shadow: 0 0 0 3px rgba(102,126,234,0.1); outline: none; }
        .btn {
            width: 100%; padding: 13px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white; border: none; border-radius: 8px;
            font-size: 16px; font-weight: bold; cursor: pointer;
            transition: transform 0.2s ease;
        }
        .btn:hover { transform: translateY(-2px); }
        .mensaje {
            padding: 12px; border-radius: 8px; margin-bottom: 15px;
            text-align: center; font-size: 14px;
        }
        .mensaje.error { background-color: #ffebee; color: #c62828; border: 1px solid #ef9a9a; }
        .mensaje.success { background-color: #e8f5e9; color: #2e7d32; border: 1px solid #81c784; }
        .toggle-link {
            display: block; text-align: center; color: #667eea;
            margin-top: 10px; font-size: 14px; cursor: pointer;
        }
        .footer { text-align: center; padding: 15px; font-size: 12px; color: #666; background: #f5f5f5; }
    </style>
    <script>
        function toggleForms() {
            const loginForm = document.getElementById('loginForm');
            const registerForm = document.getElementById('registerForm');
            loginForm.style.display = loginForm.style.display === 'none' ? 'block' : 'none';
            registerForm.style.display = registerForm.style.display === 'none' ? 'block' : 'none';
        }
    </script>
</head>
<body>
<div class="container">
    <div class="header">
        <h1>🐾 El rincon que no conoces</h1>
        <p id="formTitle">Bienvenido</p>
    </div>

    <% if (!mensaje.isEmpty()) { %>
        <div class="mensaje <%= tipoMensaje %>"><%= mensaje %></div>
    <% } %>

    <!-- LOGIN -->
    <form id="loginForm" class="form" method="POST" action="LoginServlet" style="display:block;">
        <input type="hidden" name="action" value="login">
        <div class="form-group">
            <label>Correo Electrónico</label>
            <input type="email" name="email" required placeholder="tu@email.com">
        </div>
        <div class="form-group">
            <label>Contraseña</label>
            <input type="password" name="password" required placeholder="••••••••">
        </div>
        <button type="submit" class="btn">Iniciar Sesión</button>
        <span class="toggle-link" onclick="toggleForms()">¿No tienes cuenta? Regístrate aquí</span>
    </form>

    <!-- REGISTRO -->
    <form id="registerForm" class="form" method="POST" action="LoginServlet" style="display:none;">
        <input type="hidden" name="action" value="register">
        <div class="form-group">
            <label>Nombre</label>
            <input type="text" name="nombre" required placeholder="Tu nombre">
        </div>
        <div class="form-group">
            <label>Correo Electrónico</label>
            <input type="email" name="email" required placeholder="tu@email.com">
        </div>
        <div class="form-group">
            <label>Contraseña</label>
            <input type="password" name="password" required placeholder="••••••••">
        </div>
        <div class="form-group">
            <label>Confirmar Contraseña</label>
            <input type="password" name="confirmar" required placeholder="Repite tu contraseña">
        </div>
        <button type="submit" class="btn">Registrarme</button>
        <span class="toggle-link" onclick="toggleForms()">← Volver al inicio de sesión</span>
    </form>

    <div class="footer">© 2024 El rincon que no conoces- Todos los derechos reservados</div>
</div>
</body>
</html>
