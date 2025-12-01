<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Lista de Artistas</title>
</head>
<body>
    <h2>Lista de Artistas</h2>

    <ul>
        <c:forEach var="artista" items="${artistas}">
            <li>
                <a href="/artistas/detalle/${artista.id}">
                    ${artista.nombre} ${artista.apellido}
                </a>
            </li>
        </c:forEach>
    </ul>
    <br><br>
    <a href="/artistas/formulario/agregar">Agregar nuevo artista</a>
    <br><br>
    <a href="/canciones">Ir a canciones</a>
</body>
</html>