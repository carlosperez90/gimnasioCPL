package com.example.demo.model;



import jakarta.persistence.*;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalTime;

@Entity
@Getter 
@Setter 

public class Suscripcion {
   @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalTime fechaInicio;
    private LocalTime fechaFin;

    private double precio;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;
}
