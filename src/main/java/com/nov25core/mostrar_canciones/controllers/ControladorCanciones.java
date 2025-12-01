package com.nov25core.mostrar_canciones.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import com.nov25core.mostrar_canciones.models.Cancion;
import com.nov25core.mostrar_canciones.services.ServicioArtistas;
import com.nov25core.mostrar_canciones.services.ServicioCanciones;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class ControladorCanciones {

    private final ServicioArtistas servicioArtistas;
    @Autowired
    private ServicioCanciones servicioCanciones;

    ControladorCanciones(ServicioArtistas servicioArtistas) {
        this.servicioArtistas = servicioArtistas;
    }

    // Despliega todas las canciones
    @GetMapping("/canciones")
    public String desplegarCanciones(Model model) {
        model.addAttribute("listaCanciones", servicioCanciones.obtenerTodasLasCanciones());
        return "canciones.jsp"; 
    }

    // Despliega detalle de una canción por id
    @GetMapping("/canciones/detalle/{idCancion}")
    public String desplegarDetalleCancion(@PathVariable("idCancion") Long idCancion, Model model) {
        Cancion cancion = servicioCanciones.obtenerCancionPorId(idCancion);
        model.addAttribute("cancion", cancion);
        return "detalleCancion.jsp"; 
    }

    // Despliega formulario
    @GetMapping("/canciones/formulario/agregar")
    public String formularioAgregarCancion(Model model) {
        model.addAttribute("cancion", new Cancion());

        //Enviar listas de artistas
        model.addAttribute("listaArtistas", servicioArtistas.obtenerTodosLosArtistas());
        return "agregarCancion.jsp";
    }

    //Procesar formulario para agregar
    @PostMapping("/canciones/procesa/agregar")
    public String procesarAgregarCancion(@Valid @ModelAttribute("cancion") Cancion cancion,
                                        BindingResult result,
                                        Model model) {
        //Validación
        if (result.hasErrors()) {
            //Si hay error, volver a cargar lista de artistas
            model.addAttribute("listaArtistas", servicioArtistas.obtenerTodosLosArtistas());
            return "agregarCancion.jsp";
        }
        //Obtener artista por id y enlazarlo
        cancion.setArtista(servicioArtistas.obtenerArtistaPorId(cancion.getArtista().getId()));

        this.servicioCanciones.agregarCancion(cancion);
        return "redirect:/canciones";
    }

    //Procesar formulario para editar
    @GetMapping("/canciones/formulario/editar/{idCancion}")
    public String formularioEditarCancion(Model model,      
                                        @PathVariable("idCancion") Long idCancion) {
    // Buscar la canción por id
    Cancion cancion = this.servicioCanciones.obtenerCancionPorId(idCancion);

    if (cancion == null) {
        return "redirect:/canciones";
    }

    model.addAttribute("cancion", cancion);
    return "editarCancion.jsp"; 
}
    
    // Actualiza canción
    @PutMapping("/canciones/procesa/editar/{idCancion}")
    public String procesarEditarCancion(@PathVariable("idCancion") Long idCancion,
                                    @Valid @ModelAttribute("cancion") Cancion cancion,
                                    BindingResult result) {
        if (result.hasErrors()) {
            return "editarCancion.jsp";
        }
        cancion.setId(idCancion);
        this.servicioCanciones.actualizaCancion(cancion);
        return "redirect:/canciones";
    }

    //Elimina canción
    @DeleteMapping("/canciones/eliminar/{idCancion}")
    public String eliminar(@PathVariable("idCancion") Long idCancion, HttpSession session) {

        this.servicioCanciones.eliminaCancion(idCancion);
        return "redirect:/canciones";
    }
}
