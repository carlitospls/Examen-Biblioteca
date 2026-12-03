package es.daw.bibliotecajdbc.controller;

import ch.qos.logback.core.model.Model;
import es.daw.bibliotecajdbc.service.AutorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/estadisticas")
@RequiredArgsConstructor
public class EstadisticaController {

    private final AutorService autorService;

    @GetMapping
    public String estadisticas(Model model) {
        model.addAttribute("estadisticas", autorService.estadisticas());
        return "estadisticas";
    }
}
