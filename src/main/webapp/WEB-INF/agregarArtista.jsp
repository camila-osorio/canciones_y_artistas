<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<!DOCTYPE html>
<html>
<head>
    <title>Agregar Artista</title>
</head>
<body>
    <h2>Agregar Nuevo Artista</h2>

    <form:form modelAttribute="artista" action="/artistas/procesa/agregar" method="POST">

        <p>
            <label for="nombre">Nombre:</label>
            <form:input path="nombre" id="nombre"/>
            <form:errors path="nombre"/>
        </p>

        <p>
            <label for="apellido">Apellido:</label>
            <form:input path="apellido" id="apellido"/>
            <form:errors path="apellido"/>
        </p>

        <p>
            <label for="biografia">Biografía:</label>
            <form:textarea path="biografia" id="biografia" rows="4" cols="40"/>
            <form:errors path="biografia"/>
        </p>

        <input type="submit" value="Guardar Artista"/>
    </form:form>

    <br>
    <a href="/artistas">Volver a lista de artistas</a>
</body>
</html>