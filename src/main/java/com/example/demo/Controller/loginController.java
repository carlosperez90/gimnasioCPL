package com.example.demo.Controller;

import java.security.Provider.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.example.demo.model.Usuario;
import com.example.demo.service.UsuarioService;

@Controller 
public class LoginController {

  
   

    @Autowired 
    private UsuarioService usuarioService;



    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    @GetMapping("/formLogin")
    public String mostrarFormLogin() {
        return "formLogin";
    }

    @PostMapping ("/suscripcion")
    private String guardarSus(@Valid @ModelAttribute Usuario usuario, Model model){
    
    try{
      usuarioService.guardar(usuario);
      model.addAttribute("mensaje", "Usuario añadido correctamente");
      }catch(Exception e){
        model.addAttribute("error", "Error al añadir el usuario");
      }

      return"login";

    }
    
}
