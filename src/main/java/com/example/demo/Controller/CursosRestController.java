package com.example.demo.Controller;

import java.util.List;
import com.example.demo.service.CursosService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cursos")
public class CursosRestController {

    private final CursosService cursosService;

    public CursosRestController(CursosService cursosService) {
        this.cursosService = cursosService;
    }

    @GetMapping("/niveles")
    public List<String> obtenerNiveles(@RequestParam("nombre") String nombre) {
        return cursosService.obtenerNivelesCursos(nombre);
    }
}