package org.ainhoall.controlador;

import org.ainhoall.servicio.AlbumService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/albumes")
public class AlbumController {

    private final AlbumService albumService;

    public AlbumController(AlbumService albumService) {
        this.albumService = albumService;
    }

    // GET /albumes/{id}   → templates/albumes/ficha.html
    @GetMapping("/{id}")
    public String ficha(@PathVariable Integer id, Model model) {
        model.addAttribute("album", albumService.buscarPorId(id));
        return "albumes/ficha"; // src/main/resources/templates/  +  albumes/ficha  +  .html
    }
}
