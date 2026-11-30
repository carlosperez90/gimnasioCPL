package com.example.demo.service;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.DetalleCurso;

@RestController
@RequestMapping("/api/detalleCursos")
public class DetalleCursosRestController {

    private final DetalleCursosService detalleCursosService;

    public DetalleCursosRestController(
            DetalleCursosService detalleCursosService) {
        this.detalleCursosService = detalleCursosService;
    }

   @GetMapping("/horarios")
public List<DetalleCurso> obtenerHorarios(
        @RequestParam("nombre") String nombre,
        @RequestParam("nivel") String nivel) {

    return detalleCursosService.obtenerHorarios(nombre, nivel);
}
}
