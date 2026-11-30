package com.example.demo.repository;



import com.example.demo.model.InscritosCursos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InscritosCursosRepository
        extends JpaRepository<InscritosCursos, Long> {

}
