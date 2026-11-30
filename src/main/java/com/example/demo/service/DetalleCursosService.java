package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.DetalleCurso;
import com.example.demo.repository.DetalleCursoRepository;

@Service
public class DetalleCursosService {

    private final DetalleCursoRepository detalleCursosRepository;
    

    public DetalleCursosService(
            DetalleCursoRepository detalleCursosRepository) {
        this.detalleCursosRepository = detalleCursosRepository;
    }

    public DetalleCurso buscarPorId(Long id) {
    return detalleCursosRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Horario no encontrado"));
}

    public List<DetalleCurso> obtenerHorarios(String nombre, String nivel) {
    return detalleCursosRepository.findHorarios(nombre, nivel);
}
}
