package com.example.demo.model;

import jakarta.persistence.*;

import java.time.LocalTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter 
@Setter 

public class Cursos {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;

    private String nivel;
    
 


    
}
