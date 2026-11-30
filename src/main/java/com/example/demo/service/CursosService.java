package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.model.InscritosCursos;
import com.example.demo.repository.CursosRepository;
import com.example.demo.repository.DetalleCursoRepository;
import com.example.demo.repository.InscritosCursosRepository;
import com.example.demo.service.DetalleCursosService;

@Service
public class CursosService {

    private final CursosRepository cursosRepository;
    private final DetalleCursoRepository detalleCursoRepository;
    private final InscritosCursosRepository inscritosCursosRepository;
    private final DetalleCursosService detalleCursosService;

    public CursosService(CursosRepository cursosRepository, DetalleCursoRepository detalleCursoRepository,
            InscritosCursosRepository inscritosCursosRepository,DetalleCursosService detalleCursosService) {
        this.cursosRepository = cursosRepository;
        this.detalleCursoRepository = detalleCursoRepository;
        this.inscritosCursosRepository = inscritosCursosRepository;
        this.detalleCursosService = detalleCursosService;

    }

    
    public boolean inscribir(String nombre, String email, String curso, String nivel, Long horarioId) {
        if (nombre.isBlank() || email.isBlank() || horarioId == null) {
            return false;//si los campos están vacíos devuelve falso
        }

        var horario = detalleCursoRepository.findById(horarioId).orElse(null);
       

        var inscripcion = new InscritosCursos();
        //inscripcion.setNombre(nombre.strip());
        //inscripcion.setEmail(email.strip());
        inscripcion.setFechaInscripcion(LocalDate.now());
        inscripcion.setDetalleCurso(horario);
        //inscripcion.setHorario(horario);
        inscritosCursosRepository.save(inscripcion);
        return true;
    }

    public List<String> obtenerNombresCursos() {
        return cursosRepository.findNombresCursos();
      }

     public List<String> obtenerNivelesCursos(String nombre){
        return cursosRepository.findNivelesCursos(nombre);
    }     
}
