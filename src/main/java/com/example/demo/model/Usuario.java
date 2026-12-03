package com.example.demo.model;

import java.util.Collection;

import jakarta.persistence.*;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import com.example.demo.model.security.Role;

@Entity
@Getter 
@Setter 



public class Usuario {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String nombre;
    private String email;
    private String password;
    private String telefono;


    @ManyToMany //relación muchos a muchos
    @JoinTable( //hibernate crea la tabla intermedia users_roles
        name = "users_roles", 
        joinColumns = @JoinColumn(
          name = "user_id", referencedColumnName = "id"), 
        inverseJoinColumns = @JoinColumn(
          name = "role_id", referencedColumnName = "id")) 
    private Collection<Role> roles;
}
