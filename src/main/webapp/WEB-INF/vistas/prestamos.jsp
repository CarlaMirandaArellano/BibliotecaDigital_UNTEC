<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Préstamos - Biblioteca UNTEC</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
</head>
<body>
    <div class="nav">
        <a href="${pageContext.request.contextPath}/libros">Libros</a>
        <a href="${pageContext.request.contextPath}/prestamos">Préstamos</a>
        <a href="${pageContext.request.contextPath}/logout">Cerrar sesión (${sessionScope.usuario.nombre})</a>
    </div>

    <h1>Préstamos</h1>

    <h3>Nuevo préstamo</h3>
    <form method="post" action="${pageContext.request.contextPath}/prestamos">
        <select name="libroId" required>
            <option value="">-- Selecciona un libro --</option>
            <c:forEach var="libro" items="${librosDisponibles}">
                <option value="${libro.id}"><c:out value="${libro.titulo}"/> - <c:out value="${libro.autor}"/></option>
            </c:forEach>
        </select>
        <button type="submit" class="btn btn-primary">Prestar</button>
    </form>

    <h3>Historial</h3>
    <table>
        <tr>
            <th>ID</th><th>Libro</th><th>Usuario</th><th>Fecha préstamo</th><th>Devolución</th><th>Acción</th>
        </tr>
        <c:forEach var="p" items="${prestamos}">
            <tr>
                <td><c:out value="${p.id}"/></td>
                <td><c:out value="${p.tituloLibro}"/></td>
                <td><c:out value="${p.nombreUsuario}"/></td>
                <td><c:out value="${p.fechaPrestamo}"/></td>
                <td><c:out value="${p.fechaDevolucion != null ? p.fechaDevolucion : 'Pendiente'}"/></td>
                <td>
                    <c:if test="${p.fechaDevolucion == null}">
                        <a href="${pageContext.request.contextPath}/prestamos?devolver=${p.id}&libroId=${p.libroId}"
                           class="btn btn-success">Devolver</a>
                    </c:if>
                </td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>
