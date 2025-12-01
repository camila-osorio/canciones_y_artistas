package com.nov25core.mostrar_canciones.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.nov25core.mostrar_canciones.models.Artistas;

@Repository
public interface RepositorioArtistas extends CrudRepository<Artistas, Long> {

    //Obtener todos los artistas
    List<Artistas> findAll();
} 