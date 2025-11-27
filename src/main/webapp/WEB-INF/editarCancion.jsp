<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<!DOCTYPE html>
<html>
<head>
    <title>Editar Canción</title>
</head>
<body>
    <h2>Editar Canción</h2>

    <form:form modelAttribute="cancion" action="/canciones/procesa/editar/${cancion.id}" method="POST">
        <!-- PUT -->
        <input type="hidden" name="_method" value="PUT"/>

        <p>
            <label for="titulo">Título:</label>
            <form:input path="titulo"/>
            <form:errors path="titulo"/>
        </p>

        <p>
            <label for="artista">Artista:</label>
            <form:input path="artista"/>
            <form:errors path="artista"/>
        </p>

        <p>
            <label for="album">Álbum:</label>
            <form:input path="album"/>
            <form:errors path="album"/>
        </p>

        <p>
            <label for="genero">Género:</label>
            <form:input path="genero"/>
            <form:errors path="genero"/>
        </p>

        <p>
            <label for="idioma">Idioma:</label>
            <form:input path="idioma"/>
            <form:errors path="idioma"/>
        </p>

        <input type="submit" value="Actualizar Canción"/>
    </form:form>

    <br>
    <a href="/canciones">Volver a lista de canciones</a>
</body>
</html>