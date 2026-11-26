package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CursosController {

    @GetMapping("/cursos")
    public String mostrarCursos() {
        return "cursos";
    }

    @GetMapping("/registroCursos")
    public String mostrarRegistro(@RequestParam(name = "curso", required = false) String curso, Model model) {
        model.addAttribute("curso", curso);
        return "formCursos";
    }
}
