package com.example.demo.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.example.demo.model.TipoSuscripcion;
import com.example.demo.repository.TipoSuscripcionRepository;

@Service
public class TipoSuscripcionService {

    private final TipoSuscripcionRepository tipoSuscripcionRepository;

    public TipoSuscripcionService(TipoSuscripcionRepository tipoSuscripcionRepository) {
        this.tipoSuscripcionRepository = tipoSuscripcionRepository;
    }

    public List<TipoSuscripcion> obtenerTiposSuscripcion() {//método que recorre todos los tiposSus
        return tipoSuscripcionRepository.findAll();
    }

    public List<Double> obtenerPrecios() {
    return tipoSuscripcionRepository.findPrecios();
}

    public TipoSuscripcion buscarPorId(Long id) {
    return tipoSuscripcionRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("no encontrada"));
}
}