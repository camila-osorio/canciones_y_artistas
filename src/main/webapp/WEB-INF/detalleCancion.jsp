<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Detalle de Canción</title>
</head>
<body>
    <h2>Detalle de Canción</h2>
    <p><strong>ID:</strong> ${cancion.id}</p>
    <p><strong>Título:</strong> ${cancion.titulo}</p>
    <p><strong>Artista:</strong>  ${cancion.artista.nombre} ${cancion.artista.apellido}</p>
    <p><strong>Álbum:</strong> ${cancion.album}</p>
    <p><strong>Género:</strong> ${cancion.genero}</p>
    <p><strong>Idioma:</strong> ${cancion.idioma}</p>
    <p><strong>Fecha de creación:</strong> ${cancion.fechaCreacion}</p>
    <p><strong>Fecha de actualización:</strong> ${cancion.fechaActualizacion}</p>

    <%-- Actualiza canción --%>
    <form action="/canciones/formulario/editar/${cancion.id}" method="GET">
        <input type="submit" value="Actualizar Canción"/>
    </form>

    <%-- Elimina canción --%>
    <form action="/canciones/eliminar/${cancion.id}" method="POST">
        <input type="hidden" name="_method" value="DELETE"/>
        <input type="submit" value="Eliminar Canción"/>
    </form>


    <br>
    <a href="/canciones">Volver a lista de canciones</a>
</body>
</html>