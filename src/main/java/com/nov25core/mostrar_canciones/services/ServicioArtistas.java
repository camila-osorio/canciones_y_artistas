package com.nov25core.mostrar_canciones.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nov25core.mostrar_canciones.models.Artistas;
import com.nov25core.mostrar_canciones.repositories.RepositorioArtistas;

@Service
public class ServicioArtistas {

    @Autowired
    private RepositorioArtistas repositorioArtistas;

    //Método devuelve lista de Artistas
    public List<Artistas> obtenerTodosLosArtistas(){
        return repositorioArtistas.findAll();
    }

    //Método devuelve un artista por id
    public Artistas obtenerArtistaPorId(Long id){
        return repositorioArtistas.findById(id).orElse(null);
    }

    //Agrega un nuevo artista
    public Artistas agregarArtista(Artistas artista){
        return repositorioArtistas.save(artista);
    }
}
