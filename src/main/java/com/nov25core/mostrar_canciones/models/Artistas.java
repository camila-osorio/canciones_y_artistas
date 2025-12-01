package com.nov25core.mostrar_canciones.models;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "artistas")
public class Artistas {
    //Atributos
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String apellido;
    private String biografia;
    @CreationTimestamp
    @Column(name = "fecha_creacion", updatable = false)
    private LocalDate fechaCreacion;
    //se actualiza la fecha cada vez que se actualiza
    @UpdateTimestamp
    @Column(name = "fecha_actualizacion")
    private LocalDate fechaActualizacion;
    //Relación 1:M con canciones
    @OneToMany(mappedBy = "artista")
    private List<Cancion> canciones;
    

    //Constructor vacio
    public Artistas() {
    }


    //Getters y Setters
    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public String getNombre() {
        return nombre;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public String getApellido() {
        return apellido;
    }


    public void setApellido(String apellido) {
        this.apellido = apellido;
    }


    public String getBiografia() {
        return biografia;
    }


    public void setBiografia(String biografia) {
        this.biografia = biografia;
    }


    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }


    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }


    public LocalDate getFechaActualizacion() {
        return fechaActualizacion;
    }


    public void setFechaActualizacion(LocalDate fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }


    public List<Cancion> getCanciones() {
        return canciones;
    }


    public void setCanciones(List<Cancion> canciones) {
        this.canciones = canciones;
    } 
}
