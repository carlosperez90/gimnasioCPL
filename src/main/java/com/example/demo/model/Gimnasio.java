package com.example.demo.model;

import jakarta.persistence.*;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalTime;

@Entity
@Getter 
@Setter 

public class Gimnasio {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalTime horaApertura;
    private LocalTime horaCierre;
    
    
}
