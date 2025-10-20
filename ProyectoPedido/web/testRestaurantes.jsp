<%@page import="java.util.List"%>
<%@page import="com.upec.mdp.model.Restaurante"%>
<%@page import="com.upec.mdp.controller.RestauranteJpaController"%>
<%@page import="jakarta.persistence.EntityManagerFactory"%>
<%@page import="jakarta.persistence.Persistence"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Test Restaurantes</title>
    <meta charset="UTF-8">
</head>
<body>
    <h2>Prueba de Carga de Restaurantes</h2>

    <%
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("SistemaGestionMDPU");
        RestauranteJpaController restauranteCtrl = new RestauranteJpaController(null, emf);
        List<Restaurante> lista = restauranteCtrl.findRestauranteEntities();

        if (lista == null || lista.isEmpty()) {
    %>
        <p style="color:red;">⚠️ No se encontraron restaurantes en la base de datos.</p>
    <%
        } else {
    %>
        <form action="#" method="post">
            <label>Selecciona un restaurante:</label>
            <select name="restaurante">
                <option value="">-- Selecciona --</option>
                <%
                    for (Restaurante r : lista) {
                %>
                        <option value="<%=r.getRestauranteID()%>"><%=r.getNombre()%></option>
                <%
                    }
                %>
            </select>
        </form>
    <%
        }
        emf.close();
    %>

</body>
</html>
