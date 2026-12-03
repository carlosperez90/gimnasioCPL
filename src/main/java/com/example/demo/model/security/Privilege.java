package com.example.demo.model.security;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.ManyToMany;



import java.util.Collection;

@Entity 


public class Privilege {
    @Id 
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
   
    private String name;

    @ManyToMany (mappedBy = "privileges")
    private Collection<Role> roles;//esto me lia muchisimo


}
