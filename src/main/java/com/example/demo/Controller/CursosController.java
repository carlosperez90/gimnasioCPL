package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.InscritosCursos;
import com.example.demo.service.CursosService;
import com.example.demo.service.InscritosCursosService;

@Controller
public class CursosController {

    private final CursosService cursosService;
    private final InscritosCursosService inscritosCursosService;
    

   public CursosController(
        CursosService cursosService,
        InscritosCursosService inscritosCursosService) {

            this.cursosService = cursosService;
            this.inscritosCursosService = inscritosCursosService;
}

    @GetMapping("/cursos")
    public String mostrarCursos() {
        return "cursos";
    }

    @GetMapping("/registroCursos")
public String mostrarRegistro(
        @RequestParam(name = "curso", required = false) String curso,
        Model model) {

    model.addAttribute("curso", curso);
    model.addAttribute("cursos", cursosService.obtenerNombresCursos());

    return "formCursos";
  }

  @PostMapping("/registroCurso")
        public String guardarInscripcion(
            @ModelAttribute InscritosCursos inscrito,
            Model model) {

    try {
        inscritosCursosService.guardar(inscrito);
        model.addAttribute("mensaje", "Inscripción realizada correctamente");

    } catch (Exception e) {
        model.addAttribute("error", "Error al realizar la inscripción");
    }

    model.addAttribute("cursos", cursosService.obtenerNombresCursos());

    return "formCursos";
}


}
