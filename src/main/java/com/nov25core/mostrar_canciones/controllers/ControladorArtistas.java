package com.nov25core.mostrar_canciones.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import com.nov25core.mostrar_canciones.models.Artistas;
import com.nov25core.mostrar_canciones.services.ServicioArtistas;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;



@Controller
public class ControladorArtistas {
    @Autowired
    private ServicioArtistas servicioArtistas;

    //Devuelve todos los artistas
    @GetMapping("/artistas")
    public String desplegarArtistas(Model model) {
        model.addAttribute("artistas", servicioArtistas.obtenerTodosLosArtistas());
        return "artistas.jsp";
    }
    
    //Devuelve artista por id
    @GetMapping("/artistas/detalle/{idArtista}")
    public String desplegarDetalleArtista(@PathVariable("idArtista") Long idArtista, Model model){
        model.addAttribute("artista", servicioArtistas.obtenerArtistaPorId(idArtista));
        return "detalleArtista.jsp";
    }

    //Muestra formulario agregar artista con id
    //Agregué esté método pero realmente no supe para que se usaría
    // @GetMapping("/artistas/formulario/agregar/{idArtista}")
    // public String formularioAgregarArtista(@PathVariable("idArtista") Long idArtista, Model model) {
    //     model.addAttribute("artista", new Artistas());
    //     return "agregarArtista,jsp";
    // }

    //Despliega formulario para agregar artista
    @GetMapping("/artistas/formulario/agregar")
    public String formularioAgregarArtista(Model model) {
        model.addAttribute("artista", new Artistas());
        return "agregarArtista.jsp";
    }

    //Procesa formulario agregar artista
    @PostMapping("/artistas/procesa/agregar")
    public String procesarAgregarArtista(@Valid @ModelAttribute("artista") Artistas artista,
                                        BindingResult result){
        //Valida formulario
        if (result.hasErrors()) {
            return "agregarArtista.jsp";
        }
        servicioArtistas.agregarArtista(artista);
        return "redirect:/artistas";
    }

}
