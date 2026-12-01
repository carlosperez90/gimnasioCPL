package com.example.demo.Controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

import com.example.demo.service.SuscripcionService;
import com.example.demo.service.TipoSuscripcionService;
import com.example.demo.model.Usuario;

@Controller 
public class LoginController {

    
    @Autowired
    private TipoSuscripcionService tipoSuscripcionService;

    @Autowired
    private SuscripcionService suscripcionService;

    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    @GetMapping("/formLogin")
    public String mostrarFormLogin(Model model) {
        model.addAttribute("tiposSuscripcion", tipoSuscripcionService.obtenerTiposSuscripcion());
        return "formLogin";
    }

    @PostMapping("/suscripcion")
    public String guardarSus(
            @Valid @ModelAttribute Usuario usuario,
            @RequestParam("tipoSus") Long idTipoSus,
            Model model) {
        try {
            suscripcionService.suscribir(usuario, idTipoSus);
            model.addAttribute("mensaje", "Usuario añadido correctamente");
        } catch (Exception e) {
            model.addAttribute("error", "Error al guardar la suscripción");
        }
        return "login";
    }
    
}
