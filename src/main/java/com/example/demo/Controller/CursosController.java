package com.example.demo.Controller;

import java.security.Principal;
import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Cursos;
import com.example.demo.model.DetalleCurso;
import com.example.demo.model.InscritosCursos;
import com.example.demo.service.CursosService;
import com.example.demo.service.InscritosCursosService;
import com.example.demo.service.DetalleCursosService;

@Controller
public class CursosController {

    private final CursosService cursosService;
    private final InscritosCursosService inscritosCursosService;
    private final DetalleCursosService detalleCursosService;

   public CursosController(
        CursosService cursosService,
        InscritosCursosService inscritosCursosService,
        DetalleCursosService detalleCursosService) {

    this.cursosService = cursosService;
    this.inscritosCursosService = inscritosCursosService;
    this.detalleCursosService = detalleCursosService;
}

    @GetMapping("/cursos")
    public String mostrarCursos() {
        return "cursos";
    }

    @GetMapping("/registroCursos")
public String mostrarRegistro(
        @RequestParam(name = "curso", required = false) String curso,
        Principal principal,
        Model model) {

    if (principal == null) {
        return "redirect:/login";
    }

    model.addAttribute("curso", curso);
    model.addAttribute("cursos", cursosService.obtenerNombresCursos());

    return "formCursos";
  }

  @PostMapping("/registroCurso")
public String guardarInscripcion(
        @RequestParam("nombre") String nombre,
        @RequestParam("horario") Long idDetalleCurso,
        Principal principal,
        Model model) {

    if (principal == null) {
        return "redirect:/login";
    }

    try {
        InscritosCursos inscrito = new InscritosCursos();

        DetalleCurso detalle = detalleCursosService.buscarPorId(idDetalleCurso);

        inscrito.setNombre(nombre);
        inscrito.setDetalleCurso(detalle);
        inscrito.setFechaInscripcion(LocalDate.now());

        inscritosCursosService.guardar(inscrito);

        model.addAttribute("mensaje", "Inscripción realizada correctamente");

    } catch (Exception e) {
        model.addAttribute("error", "Error al realizar la inscripción");
    }

    model.addAttribute("cursos", cursosService.obtenerNombresCursos());

    return "formCursos";
}


}
