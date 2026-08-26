<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Formulario Libro - Biblioteca UNTEC</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
</head>
<body>
    <h1><c:choose><c:when test="${not empty libro}">Editar</c:when><c:otherwise>Agregar</c:otherwise></c:choose> Libro</h1>

    <div class="form-card">
        <form method="post" action="${pageContext.request.contextPath}/libros">
            <c:if test="${not empty libro}">
                <input type="hidden" name="id" value="${libro.id}"/>
            </c:if>

            <label>Título:</label>
            <input type="text" name="titulo" value="<c:out value='${libro.titulo}'/>" required/>

            <label>Autor:</label>
            <input type="text" name="autor" value="<c:out value='${libro.autor}'/>" required/>

            <label>ISBN:</label>
            <input type="text" name="isbn" value="<c:out value='${libro.isbn}'/>"/>

            <button type="submit">Guardar</button>
            <a href="${pageContext.request.contextPath}/libros">Cancelar</a>
        </form>
    </div>
</body>
</html>
