package com.example.demo.model;

import jakarta.persistence.*;

import java.time.LocalTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter 
@Setter 

public class DetalleCurso {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    
    private int duracionHoras;
    private String dias;
    private LocalTime horas;
    private int cupo;
    
    
    @ManyToOne 
    @JoinColumn(name = "id_curso")
    private Cursos curso;

    
}
