package es.daw.bibliotecajdbc.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/estadisticas")
@RequiredArgsConstructor
public class EstadisticasController {

    @GetMapping
    public String estadisticas() {


        return "autores/estadisticas";
    }

}
