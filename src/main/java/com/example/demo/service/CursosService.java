package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.repository.CursosRepository;

@Service
public class CursosService {

    private final CursosRepository cursosRepository;

    public CursosService(CursosRepository cursosRepository) {
        this.cursosRepository = cursosRepository;
    }

    public List<String> obtenerNombresCursos() {
        return cursosRepository.findNombresCursos();
      }

     public List<String> obtenerNivelesCursos(String nombre){
        return cursosRepository.findNivelesCursos(nombre);
    }     
}
