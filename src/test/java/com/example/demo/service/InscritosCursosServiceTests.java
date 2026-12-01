package com.example.demo.service;

import java.time.LocalDate;
import com.example.demo.model.InscritosCursos;
import com.example.demo.repository.InscritosCursosRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class InscritosCursosServiceTests {

    private final InscritosCursosRepository inscritosCursosRepository =
            Mockito.mock(InscritosCursosRepository.class);
    private final InscritosCursosService inscritosCursosService =
            new InscritosCursosService(inscritosCursosRepository);

    @Test
    void guardarReturnsWhatTheRepositorySaved() {
        var inscrito = new InscritosCursos();
        inscrito.setFechaInscripcion(LocalDate.now());
        var saved = new InscritosCursos();
        Mockito.when(inscritosCursosRepository.save(inscrito)).thenReturn(saved);

        Assertions.assertEquals(saved, inscritosCursosService.guardar(inscrito));
        Mockito.verify(inscritosCursosRepository).save(inscrito);
    }

    @Test
    void guardarPropagatesRepositoryFailures() {
        var inscrito = new InscritosCursos();
        Mockito.when(inscritosCursosRepository.save(inscrito))
                .thenThrow(new RuntimeException("save failed"));

        Assertions.assertThrows(RuntimeException.class,
                () -> inscritosCursosService.guardar(inscrito));
    }
}
