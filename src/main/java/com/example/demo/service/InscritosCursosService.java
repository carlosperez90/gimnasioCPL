package com.example.demo.service;



import org.springframework.stereotype.Service;

import com.example.demo.model.InscritosCursos;
import com.example.demo.repository.InscritosCursosRepository;
@Service
public class InscritosCursosService {

    private final InscritosCursosRepository inscritosCursosRepository;

    public InscritosCursosService(
            InscritosCursosRepository inscritosCursosRepository) {
        this.inscritosCursosRepository = inscritosCursosRepository;
    }

    public InscritosCursos guardar(InscritosCursos inscrito) {
        return inscritosCursosRepository.save(inscrito);
    }
}