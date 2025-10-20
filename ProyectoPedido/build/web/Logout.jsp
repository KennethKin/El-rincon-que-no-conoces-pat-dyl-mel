<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    // Invalidar la sesión actual
    session.invalidate();
    
    // Redirigir al login con mensaje de cierre de sesión exitoso
    response.sendRedirect("Login.jsp?logout=success");
%>