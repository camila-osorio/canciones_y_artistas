<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Detalle del Artista</title>
</head>
<body>
    <h2>Detalle del Artista</h2>

    <p><strong>ID:</strong> ${artista.id}</p>
    <p><strong>Nombre:</strong> ${artista.nombre}</p>
    <p><strong>Apellido:</strong> ${artista.apellido}</p>
    <p><strong>Biografía:</strong> ${artista.biografia}</p>
    <p><strong>Fecha de creación:</strong> ${artista.fechaCreacion}</p>
    <p><strong>Fecha de actualización:</strong> ${artista.fechaActualizacion}</p>

    <h3>Canciones del artista:</h3>
    <ul>
        <c:forEach var="cancion" items="${artista.canciones}">
            <li>${cancion.titulo} (${cancion.album}, ${cancion.genero}, ${cancion.idioma})</li>
        </c:forEach>
    </ul>

    <br>
    <a href="/artistas">Volver a lista de artistas</a>
</body>
</html>