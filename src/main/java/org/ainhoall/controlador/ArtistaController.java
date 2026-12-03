package org.ainhoall.controlador;

import org.springframework.ui.Model;
import org.ainhoall.servicio.ArtistaService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/artistas")
public class ArtistaController {

    private final ArtistaService artistaService;

    public ArtistaController(ArtistaService artistaService) {
        this.artistaService = artistaService;
    }

    @GetMapping
    public String inicio() {
        return "redirect:/artistas/buscar";
    }

    // GET /artistas/buscar?texto=...   → templates/artistas/buscar.html
    @GetMapping("/buscar")
    public String buscar(@RequestParam(defaultValue = "") String texto, Model model) {
        // El texto vuelve a la vista para que el formulario lo muestre otra vez
        model.addAttribute("texto", texto);
        // Solo se busca si han escrito algo: si no, la vista no recibe "artistas"
        if (!texto.isBlank()) {
            model.addAttribute("artistas", artistaService.buscarPorNombre(texto));
        }
        return "artistas/buscar";
    }

    // GET /artistas/{id}   → templates/artistas/ficha.html
    @GetMapping("/{id}")
    public String ficha(@PathVariable Integer id, Model model) {
        model.addAttribute("artista", artistaService.buscarPorId(id));
        return "artistas/ficha";
    }
}
