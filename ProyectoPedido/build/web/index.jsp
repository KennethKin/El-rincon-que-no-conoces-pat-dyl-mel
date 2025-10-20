<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    // Obtener datos de sesión
    Integer usuarioID = (Integer) session.getAttribute("usuarioID");
    String nombreUsuario = (String) session.getAttribute("nombreUsuario");
    String rolUsuario = (String) session.getAttribute("rolUsuario");
    boolean sesionActiva = (usuarioID != null);
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>FurrMeet EC</title>
    <style>
        body {
            font-family: 'Courier New', Courier, monospace;
            margin: 0;
            padding-top: 10%;
            background-color: white;
        }
        .navbar {
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            display: flex;
            justify-content: space-between;
            align-items: center;
            background-color: #333;
            padding: 1%;
            z-index: 1000;
        }
        .navbar-left {
            display: flex;
            align-items: center;
        }
        .navbar-right {
            display: flex;
            align-items: center;
            gap: 15px;
        }
        .navbar a {
            padding: 1.5%;
            display: block;
            color: white;
            text-align: center;
            text-decoration: none;
        }
        .navbar a:hover {
            background-color: #ddd;
            color: black;
        }
        .logo {
            height: 70px;
            margin-right: 30px;
        }
        .user-info {
            color: white;
            padding: 10px 15px;
            background-color: rgba(255, 255, 255, 0.1);
            border-radius: 5px;
            font-size: 14px;
        }
        .user-info strong {
            color: #667eea;
        }
        .btn-logout {
            background-color: #dc3545;
            color: white;
            padding: 10px 20px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-family: 'Courier New', Courier, monospace;
            font-size: 14px;
            text-decoration: none;
            display: inline-block;
            transition: background-color 0.3s ease;
        }
        .btn-logout:hover {
            background-color: #c82333;
        }
        .carousel-container {
            width: 100%;
            height: 50vh;
            overflow: hidden;
            position: relative;
            margin-top: 0;
        }
        .carousel-images {
            display: flex;
            transition: transform 0.5s ease-in-out;
            height: 100%;
            gap: 10px;
        }
        .carousel-images img {
            width: 100%;
            height: 100%;
            object-fit: cover;
            display: block;
            gap: 10px;
        }
        .carousel-nav {
            position: absolute;
            top: 50%;
            width: 100%;
            display: flex;
            justify-content: space-between;
            transform: translateY(-50%);
        }
        .carousel-nav button {
            background-color: rgba(0, 0, 0, 0.5);
            border: none;
            color: white;
            padding: 2%;
            cursor: pointer;
        }
        .carousel-nav button:hover {
            background-color: rgba(0, 0, 0, 0.7);
        }
        .content {
            display: flex;
            justify-content: space-around;
            align-items: center;
            margin: 2% auto;
            max-width: 90%;
        }
        .video-container,
        .text-container {
            width: 45%;
        }
        .map-container {
            margin: 2% auto;
            width: 50%;
        }
        iframe {
            width: 100%;
            height: 35vh;
            border: 0;
        }
        .footer {
            background-color: #002147;
            color: white;
            text-align: center;
            padding: 20px;
            margin-top: 20px;
        }
        .footer a {
            color: white;
            margin: 0 10px;
            text-decoration: none;
            font-size: 24px;
        }
        .footer img {
            width: 30px;
            height: 30px;
        }
        .welcome-banner {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 15px;
            text-align: center;
            margin-top: 80px;
            animation: slideDown 0.5s ease;
        }
        @keyframes slideDown {
            from {
                opacity: 0;
                transform: translateY(-20px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }
        .logo-text {
    font-size: 28px;
    font-weight: bold;
    color: white;
    text-decoration: none;
    margin-right: 30px;
    font-family: 'Courier New', Courier, monospace;
    transition: color 0.3s ease;
}
.logo-text:hover {
    color: #667eea;
}

    </style>
    <link rel="shortcut icon" href="ico.ico" />
</head>
<body>
</head>
<body>
    <div class="navbar">
<div class="navbar-left">
    <a href="index.jsp" class="logo-text">El rincón que no conoces</a>
    <% if (sesionActiva) { %>
        <% if ("administrador".equalsIgnoreCase(rolUsuario)) { %>
            <a href="tienda.jsp">Registros</a>
            <a href="menu.jsp">Menú</a>
        <% } else if ("cliente".equalsIgnoreCase(rolUsuario)) { %>
            <a href="pedido.jsp">Pedido</a>
        <% } %>
    <% } else { %>
        <a href="Login.jsp">Login</a>
        <a href="tienda.jsp">Registros</a>
        <a href="menu.jsp">Menú</a>
    <% } %>
</div>
        <div class="navbar-right">
            <% if (sesionActiva) { %>
                <div class="user-info">
                    👤 <strong><%= nombreUsuario %></strong> (<%= rolUsuario %>)
                </div>
                <a href="Logout.jsp" class="btn-logout">Cerrar Sesión</a>
            <% } %>
        </div>
    </div>
    <% if (sesionActiva) { %>
        <div class="welcome-banner">
            <h2>¡Bienvenido/a, <%= nombreUsuario %>! 🎉</h2>
            <p>Estás conectado como <%= rolUsuario %></p>
        </div>
    <% } %>

    <div class="carousel-container">
        <div class="carousel-images" id="carousel-images">
            <img src="img/index1img.jpg" alt="Imagen 1">
            <img src="img/index2img.jpg" alt="Imagen 2">
            <img src="img/index3img.jpg" alt="Imagen 3">
            <img src="img/index4img.jpg" alt="Imagen 4">
        </div>
        <div class="carousel-nav">
            <button onclick="prevImage()">&#10094;</button>
            <button onclick="nextImage()">&#10095;</button>
        </div>
    </div>

    <div class="content">
        <div class="video-container">
            <h3>¿Quienes somos?</h3>
            <iframe width="100%" height="100%" src="https://www.youtube.com/embed/NpYfJkap2Pc?si=8Xmn70drrfig1CmJ" title="SPEEDPAINT | In the Depths | Kemono furry art" frameborder="0" allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share" referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe>
        </div>
        <div class="text-container">
            <p>Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua.</p>
        </div>
    </div>

    <div class="map-container">
        <h3>¿Donde Encontrarnos?</h3>
        <iframe src="https://www.google.com/maps/embed?pb=!1m18!1m12!1m3!1d255347.0184016594!2d-78.59535206608318!3d-0.18659357801767493!2m3!1f0!2f0!3f0!3m2!1i1024!2i768!4f13.1!3m3!1m2!1s0x91d59a4002427c9f%3A0x44b991e158ef5572!2sQuito!5e0!3m2!1ses!2sec!4v1740493438415!5m2!1ses!2sec"></iframe>
    </div>

    <div class="footer">
        <p>Síguenos en:</p>
        <a href="#"><img src="img/facebook-icon.png" alt="Facebook"></a>
        <a href="#"><img src="img/whatsapp-icon.png" alt="WhatsApp"></a>
        <a href="https://www.tiktok.com/@furrmeet_ec"><img src="img/tiktok-icon.png" alt="TikTok"></a>
        <p>Contacto: furrmeet@outlook.com</p>
    </div>

    <script>
        let currentIndex = 0;
        const images = document.querySelectorAll('.carousel-images img');
        const totalImages = images.length;

        function showImage(index) {
            const carousel = document.getElementById('carousel-images');
            if (index >= totalImages) {
                currentIndex = 0;
            } else if (index < 0) {
                currentIndex = totalImages - 1;
            } else {
                currentIndex = index;
            }
            carousel.style.transform = `translateX(-${currentIndex * 100}%)`;
        }

        function nextImage() {
            showImage(currentIndex + 1);
        }

        function prevImage() {
            showImage(currentIndex - 1);
        }

        // Auto-avanzar cada 5 segundos
        setInterval(() => {
            nextImage();
        }, 5000);
    </script>
</body>
</html>