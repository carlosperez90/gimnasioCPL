package com.example.demo.model;



import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;


@Entity
@Getter 
@Setter 

public class Suscripcion {
   @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private double precio;

    
private boolean activo;

    @ManyToOne
    @JoinColumn(name = "id_tipoSus")
    private TipoSuscripcion tipoSuscripcion;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;
}
