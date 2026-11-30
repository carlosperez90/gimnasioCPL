package com.example.demo.model;
import java.time.LocalDate;
import jakarta.persistence.*;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter 
@Setter 

public class InscritosCursos {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
  
   private String nombre;

    private LocalDate fechaInscripcion;

    @ManyToOne
    @JoinColumn(name = "id_suscripcion")
    private Suscripcion suscripcion;

    @ManyToOne
    @JoinColumn(name = "id_detalle_curso")
    private DetalleCurso detalleCurso;
    
}
