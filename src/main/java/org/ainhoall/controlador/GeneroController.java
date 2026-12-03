package org.ainhoall.controlador;

import org.ainhoall.dto.GeneroResumen;
import org.ainhoall.modelo.Album;
import org.ainhoall.modelo.Genero;
import org.ainhoall.servicio.ArtistaService;
import org.ainhoall.servicio.GeneroService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@RequestMapping("/generos")
public class GeneroController {

    private final GeneroService generoService;

    public GeneroController(GeneroService generoService) {
        this.generoService = generoService;
    }

    // GET /generos   → templates/generos/lista.html
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("generos", generoService.listar());
        return "generos/lista";
    }
}
