<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.*, com.upec.mdp.model.Menu" %>
<%
    // Obtener sesión y rol del usuario
    Integer usuarioID = (Integer) session.getAttribute("usuarioID");
    String nombreUsuario = (String) session.getAttribute("nombreUsuario");
    String rolUsuario = (String) session.getAttribute("rolUsuario");
    boolean sesionActiva = (usuarioID != null);

    // Obtener lista de menús enviada por el servlet
    List<Menu> menus = (List<Menu>) request.getAttribute("menus");
    if (menus == null) {
        menus = List.of(); // lista vacía si no hay datos
    }

    // Mapear menús por categorías
    Map<String, List<Menu>> categorias = new LinkedHashMap<>();
    for (Menu m : menus) {
        String categoria = "Otros";
        String nombre = m.getNombrePlato().toLowerCase();
        if(nombre.contains("hamburguesa")) categoria = "Hamburguesas";
        else if(nombre.contains("pizza")) categoria = "Pizzas";
        else if(nombre.contains("jugo") || nombre.contains("coca") || nombre.contains("agua")) categoria = "Bebidas";
        else if(nombre.contains("helado") || nombre.contains("pastel") || nombre.contains("brownie")) categoria = "Postres";

        categorias.computeIfAbsent(categoria, k -> new ArrayList<>()).add(m);
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Pedidos - FurrMeet EC</title>
    <style>
        body { font-family: 'Courier New', monospace; margin:0; padding-top:10%; background:white; }
        .navbar { position:fixed; top:0; left:0; width:100%; display:flex; justify-content:space-between; align-items:center; background:#333; padding:1%; z-index:1000; }
        .navbar-left { display:flex; align-items:center; }
        .navbar-right { display:flex; align-items:center; gap:15px; }
        .navbar a { padding:1.5%; color:white; text-decoration:none; }
        .navbar a:hover { background:#ddd; color:black; }
        .logo { height:70px; margin-right:30px; }
        .user-info { color:white; padding:10px 15px; background:rgba(255,255,255,0.1); border-radius:5px; font-size:14px; }
        .user-info strong { color:#667eea; }
        .btn-logout { background:#dc3545; color:white; padding:10px 20px; border:none; border-radius:5px; cursor:pointer; font-size:14px; text-decoration:none; transition:0.3s; }
        .btn-logout:hover { background:#c82333; }
        .welcome-banner { background:linear-gradient(135deg,#667eea 0%,#764ba2 100%); color:white; padding:15px; text-align:center; margin-top:80px; animation:slideDown 0.5s ease; }
        @keyframes slideDown { from{opacity:0; transform:translateY(-20px);} to{opacity:1; transform:translateY(0);} }
        .pedido-container { max-width:1200px; margin:30px auto; padding:20px; }
        .pedido-title { text-align:center; color:#333; margin-bottom:30px; }
        .menu-categories { display:grid; grid-template-columns:repeat(auto-fit,minmax(300px,1fr)); gap:20px; margin-bottom:30px; }
        .category-card { border:2px solid #667eea; border-radius:10px; padding:20px; background:#f9f9f9; }
        .category-title { color:#667eea; font-size:20px; font-weight:bold; margin-bottom:15px; border-bottom:2px solid #667eea; padding-bottom:10px; }
        .menu-item { display:flex; justify-content:space-between; align-items:center; padding:10px; margin:10px 0; background:white; border-radius:5px; border:1px solid #ddd; }
        .item-info { flex:1; }
        .item-name { font-weight:bold; color:#333; }
        .item-price { color:#667eea; font-size:14px; margin-top:5px; }
        .item-controls { display:flex; align-items:center; gap:10px; }
        .quantity-btn { background:#667eea; color:white; border:none; width:30px; height:30px; border-radius:5px; cursor:pointer; font-size:18px; transition:0.3s; }
        .quantity-btn:hover { background:#764ba2; }
        .quantity-display { width:40px; text-align:center; font-weight:bold; font-size:16px; }
        .cart-summary { position:fixed; bottom:0; left:0; right:0; background:#333; color:white; padding:20px; display:flex; justify-content:space-between; align-items:center; box-shadow:0 -2px 10px rgba(0,0,0,0.2); }
        .cart-info { display:flex; gap:30px; align-items:center; }
        .cart-total { font-size:20px; font-weight:bold; }
        .btn-order { background:#28a745; color:white; padding:15px 30px; border:none; border-radius:5px; cursor:pointer; font-size:16px; font-weight:bold; transition:0.3s; }
        .btn-order:hover { background:#218838; }
        .btn-order:disabled { background:#6c757d; cursor:not-allowed; }
        .footer { background:#002147; color:white; text-align:center; padding:20px; margin-top:100px; }
        .footer a { color:white; margin:0 10px; text-decoration:none; font-size:24px; }
        .footer img { width:30px; height:30px; }
    </style>
    <link rel="shortcut icon" href="ico.ico" />
</head>
<body>
    <div class="navbar">
        <div class="navbar-left">
            <img src="img/logo.png" alt="logo" class="logo">
            <a href="index.jsp">Inicio</a>
            <a href="pedido.jsp">Pedido</a>
        </div>
        <div class="navbar-right">
            <% if(sesionActiva){ %>
                <div class="user-info">👤 <strong><%= nombreUsuario %></strong> (<%= rolUsuario %>)</div>
                <a href="Logout.jsp" class="btn-logout">Cerrar Sesión</a>
            <% } else { %>
                <a href="Login.jsp" class="btn-logout">Login</a>
            <% } %>
        </div>
    </div>

    <div class="welcome-banner">
        <h2>🍕 Realiza tu Pedido 🍔</h2>
        <p>Selecciona los productos que deseas ordenar</p>
    </div>

    <div class="pedido-container">
        <h1 class="pedido-title">Menú Disponible</h1>

        <div class="menu-categories">
            <% for (Map.Entry<String, List<Menu>> entry : categorias.entrySet()) { %>
                <div class="category-card">
                    <div class="category-title">🍴 <%= entry.getKey() %></div>
                    <% for (Menu m : entry.getValue()) { %>
                        <div class="menu-item">
                            <div class="item-info">
                                <div class="item-name"><%= m.getNombrePlato() %></div>
                                <div class="item-price">$<%= m.getPrecio() %></div>
                                <% if("administrador".equalsIgnoreCase(rolUsuario)) { %>
                                    <div><a href="editarMenu.jsp?id=<%= m.getMenuID() %>">✏️ Editar</a></div>
                                <% } %>
                            </div>
                            <% if(!"administrador".equalsIgnoreCase(rolUsuario)) { %>
                            <div class="item-controls">
                                <button class="quantity-btn" onclick="decreaseQuantity(this)">-</button>
                                <span class="quantity-display">0</span>
                                <button class="quantity-btn" onclick="increaseQuantity(this, <%= m.getPrecio() %>)">+</button>
                            </div>
                            <% } %>
                        </div>
                    <% } %>
                </div>
            <% } %>
        </div>
    </div>

    <div class="cart-summary">
        <div class="cart-info">
            <div><strong>Productos:</strong> <span id="totalItems">0</span></div>
            <div class="cart-total"><strong>Total:</strong> $<span id="totalPrice">0.00</span></div>
        </div>
        <button class="btn-order" id="orderBtn" onclick="realizarPedido()" disabled>Realizar Pedido</button>
    </div>

    <div class="footer">
        <p>Síguenos en:</p>
        <a href="#"><img src="img/facebook-icon.png" alt="Facebook"></a>
        <a href="#"><img src="img/whatsapp-icon.png" alt="WhatsApp"></a>
        <a href="https://www.tiktok.com/@furrmeet_ec"><img src="img/tiktok-icon.png" alt="TikTok"></a>
        <p>Contacto: furrmeet@outlook.com</p>
    </div>

    <script>
        let totalItems = 0;
        let totalPrice = 0;

        function increaseQuantity(btn, price) {
            const quantityDisplay = btn.previousElementSibling;
            let currentQuantity = parseInt(quantityDisplay.textContent);
            currentQuantity++;
            quantityDisplay.textContent = currentQuantity;
            totalItems++;
            totalPrice += price;
            updateCart();
        }

        function decreaseQuantity(btn) {
            const quantityDisplay = btn.nextElementSibling;
            let currentQuantity = parseInt(quantityDisplay.textContent);
            if(currentQuantity>0){
                currentQuantity--;
                quantityDisplay.textContent=currentQuantity;

                const menuItem=btn.closest('.menu-item');
                const priceText=menuItem.querySelector('.item-price').textContent;
                const price=parseFloat(priceText.replace('$',''));
                totalItems--;
                totalPrice-=price;
                updateCart();
            }
        }

        function updateCart(){
            document.getElementById('totalItems').textContent=totalItems;
            document.getElementById('totalPrice').textContent=totalPrice.toFixed(2);
            document.getElementById('orderBtn').disabled = totalItems===0;
        }

        function realizarPedido(){
            if(totalItems>0){
                alert(`¡Pedido realizado con éxito!\n\nTotal de productos: ${totalItems}\nTotal a pagar: $${totalPrice.toFixed(2)}`);
                // reiniciar carrito
                document.querySelectorAll('.quantity-display').forEach(d=>d.textContent='0');
                totalItems=0; totalPrice=0; updateCart();
            }
        }
    </script>
</body>
</html>
