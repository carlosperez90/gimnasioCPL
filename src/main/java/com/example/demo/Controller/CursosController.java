package com.example.demo.Controller;

import java.security.Principal;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Cursos;
import com.example.demo.model.DetalleCurso;
import com.example.demo.model.Usuario;

import com.example.demo.model.InscritosCursos;
import com.example.demo.model.Suscripcion;
import com.example.demo.service.CursosService;
import com.example.demo.service.UsuarioService;
import com.example.demo.service.InscritosCursosService;
import com.example.demo.service.SuscripcionService;
import com.example.demo.service.DetalleCursosService;
import com.example.demo.repository.UsuarioRepository;


@Controller
public class CursosController {

    private final CursosService cursosService;
    private final UsuarioService usuarioService;
    private final InscritosCursosService inscritosCursosService;
    private final DetalleCursosService detalleCursosService;
    private final UsuarioRepository usuarioRepository;

   public CursosController(
        CursosService cursosService,UsuarioService usuarioService,
        InscritosCursosService inscritosCursosService,
        DetalleCursosService detalleCursosService,UsuarioRepository usuarioRepository) {

    this.cursosService = cursosService;
    this.usuarioService = usuarioService;
    this.inscritosCursosService = inscritosCursosService;
    this.detalleCursosService = detalleCursosService;
    this.usuarioRepository = usuarioRepository;
    
}  

@Autowired
private SuscripcionService suscripcionService;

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

    Usuario usuario = usuarioRepository
        .findByEmailIgnoreCase(principal.getName())//busca el nombre del user a través del mail
        .orElse(null);

 
    model.addAttribute("nombre", usuario.getNombre());
    model.addAttribute("email", usuario.getEmail());
    model.addAttribute("curso", curso);
    model.addAttribute("cursos", cursosService.obtenerNombresCursos());

    return "formCursos";
  }

  @PostMapping("/registroCurso")
public String guardarInscripcion(
        @RequestParam("horario") Long idDetalleCurso,
        Principal principal,
        Model model) {

    if (principal == null) {
        return "redirect:/login";
    }

    try {
        InscritosCursos inscrito = new InscritosCursos();

        DetalleCurso detalle = detalleCursosService.buscarPorId(idDetalleCurso);
        
        Usuario usuario = usuarioService.buscarPorEmail(principal.getName());

         Suscripcion suscripcion = suscripcionService.buscarSuscripcionActiva(usuario);

        inscrito.setNombre(usuario.getNombre());
        model.addAttribute("email", usuario.getEmail());
        inscrito.setDetalleCurso(detalle);
        inscrito.setFechaInscripcion(LocalDate.now());

        inscritosCursosService.guardar(inscrito);
        inscrito.setSuscripcion(suscripcion);

        model.addAttribute("mensaje", "Inscripción realizada correctamente");

    } catch (Exception e) {
        model.addAttribute("error", "Error al realizar la inscripción");
    }

    model.addAttribute("cursos", cursosService.obtenerNombresCursos());

    return "formCursos";
}


}
