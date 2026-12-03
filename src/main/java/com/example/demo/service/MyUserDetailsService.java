package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.repository.UsuarioRepository;
import com.example.demo.model.Usuario;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
private UsuarioRepository usuarioRepository;
    
    @Override
  public UserDetails loadUserByUsername(String username)//metodo encargado de buscar al usuario cuando se logueé
        throws UsernameNotFoundException {

           Usuario usuario = usuarioRepository.findByEmail(username);//se busca en la tabla usuario cuyo mail coincida con el del login

           if (usuario == null) {//se comprueba si el usuario que acaba de ingresar existe en la BBDD
            throw new UsernameNotFoundException("Usuario no encontrado");
           }

           return null;
}

}
