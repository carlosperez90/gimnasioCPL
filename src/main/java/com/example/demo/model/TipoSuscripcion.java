package com.example.demo.model;



import jakarta.persistence.*;
import java.util.List;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter 
@Setter 

public class TipoSuscripcion {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   private String nombre;

    private String descripcion;
    private String periocidad;

    private double precio;
    
}
