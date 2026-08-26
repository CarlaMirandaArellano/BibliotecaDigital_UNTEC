<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Libros - Biblioteca UNTEC</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
</head>
<body>
    <div class="nav">
        <a href="${pageContext.request.contextPath}/libros">Libros</a>
        <a href="${pageContext.request.contextPath}/prestamos">Préstamos</a>
        <a href="${pageContext.request.contextPath}/logout">Cerrar sesión (${sessionScope.usuario.nombre})</a>
    </div>
    <c:if test="${not empty sessionScope.errorEliminar}">
        <p style="color:red; font-weight:bold; background:#ffe0e0; padding:0.7rem; border-radius:4px;">
            ${sessionScope.errorEliminar}
        </p>
        <c:remove var="errorEliminar" scope="session"/>
    </c:if>

    <h1>Catálogo de Libros</h1>

    <a href="${pageContext.request.contextPath}/libros?nuevo=true" class="btn btn-primary">+ Agregar libro</a>

    <table>
        <tr>
            <th>ID</th><th>Título</th><th>Autor</th><th>ISBN</th><th>Estado</th><th>Acciones</th>
        </tr>
        <c:forEach var="libro" items="${libros}">
            <tr>
                <td><c:out value="${libro.id}"/></td>
                <td><c:out value="${libro.titulo}"/></td>
                <td><c:out value="${libro.autor}"/></td>
                <td><c:out value="${libro.isbn}"/></td>
                <td>
                    <c:choose>
                        <c:when test="${libro.disponible}">
                            <span class="disponible">Disponible</span>
                        </c:when>
                        <c:otherwise>
                            <span class="no-disponible">Prestado</span>
                        </c:otherwise>
                    </c:choose>
                </td>
                <td>
                    <a href="${pageContext.request.contextPath}/libros?id=${libro.id}" class="btn btn-warning">Editar</a>
                    <a href="${pageContext.request.contextPath}/libros?eliminar=${libro.id}" class="btn btn-danger"
                       onclick="return confirm('¿Eliminar este libro?')">Eliminar</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>
