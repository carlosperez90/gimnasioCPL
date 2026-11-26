package com.example.demo.Controller;

import java.security.Principal;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;


//clase para gestionar boton cerrar sesion
@ControllerAdvice
public class NavbarAdvice {

    @ModelAttribute("logueado")
    public boolean estaLogueado(Principal principal) {
        return principal != null;
    }
}