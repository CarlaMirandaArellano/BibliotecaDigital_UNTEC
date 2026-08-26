<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login - Biblioteca UNTEC</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
</head>
<body>
    <div class="login-card">
        <h2>Biblioteca UNTEC</h2>
        <c:if test="${not empty error}">
            <p class="error"><c:out value="${error}"/></p>
        </c:if>
        <form method="post" action="${pageContext.request.contextPath}/login">
            <label>Email:</label>
            <input type="email" name="email" required/>
            <label>Contraseña:</label>
            <input type="password" name="password" required/>
            <button type="submit">Ingresar</button>
        </form>

        <div style="margin-top:1.5rem; padding:0.8rem; background:#f0e8d8; border:1px solid #c4a882; border-radius:4px; font-size:0.85rem; color:#5c3317;">
            <strong>Credenciales de prueba:</strong><br>
            Email: admin@untec.cl<br>
            Contraseña: admin123
        </div>
    </div>
</body>
</html>
