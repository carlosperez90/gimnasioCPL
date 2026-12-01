package com.example.demo.service;

import java.util.Optional;
import java.util.List;
import com.example.demo.model.DetalleCurso;
import com.example.demo.model.InscritosCursos;
import com.example.demo.repository.CursosRepository;
import com.example.demo.repository.DetalleCursoRepository;
import com.example.demo.repository.InscritosCursosRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.MockingDetails;
import org.mockito.Mockito;

public class CursosServiceTests {

    private final CursosRepository cursosRepository = Mockito.mock(CursosRepository.class);
    private final DetalleCursoRepository detalleCursoRepository =
            Mockito.mock(DetalleCursoRepository.class);
    private final InscritosCursosRepository inscritosCursosRepository =
            Mockito.mock(InscritosCursosRepository.class);
    private final DetalleCursosService detalleCursosService = Mockito.mock(DetalleCursosService.class);
    private final CursosService cursosService = new CursosService(cursosRepository,
            detalleCursoRepository, inscritosCursosRepository, detalleCursosService);

    @Test
    void inscribirRejectsBlankName() {
        Assertions.assertFalse(cursosService.inscribir("", "ana@test.test", "Yoga", "Avanzado", 10L));
        Assertions.assertEquals(0, countSaves());
    }

    @Test
    void inscribirRejectsBlankEmail() {
        Assertions.assertFalse(cursosService.inscribir("Ana", " ", "Yoga", "Avanzado", 10L));
        Assertions.assertEquals(0, countSaves());
    }

    @Test
    void inscribirRejectsWithoutHorarioId() {
        Assertions.assertFalse(cursosService.inscribir("Ana", "ana@test.test", "Yoga", "Avanzado", null));
        Assertions.assertEquals(0, countSaves());
    }

    @Test
    void inscribeWhenTheHorarioExists() {
        var horario = new DetalleCurso();
        Mockito.when(detalleCursoRepository.findById(10L)).thenReturn(Optional.of(horario));

        Assertions.assertTrue(cursosService.inscribir("Ana", "ana@test.test", "Yoga", "Avanzado", 10L));

        Assertions.assertEquals(1, countSaves());
        Assertions.assertEquals(horario, lastSavedInscrito().getDetalleCurso());
    }

    @Test
    void inscribeStoresNullDetalleWhenTheHorarioIsNotFound() {
        Mockito.when(detalleCursoRepository.findById(99L)).thenReturn(Optional.empty());

        Assertions.assertTrue(cursosService.inscribir("Ana", "ana@test.test", "Yoga", "Avanzado", 99L));

        // NOTE: the current implementation keeps saving even when the horario is not found
        Assertions.assertEquals(1, countSaves());
        Assertions.assertNull(lastSavedInscrito().getDetalleCurso());
    }

    @Test
    void obtenerNombresCursosReturnsTheNamesFound() {
        Mockito.when(cursosRepository.findNombresCursos())
                .thenReturn(List.of("Yoga", "Pilates"));

        Assertions.assertEquals(List.of("Yoga", "Pilates"), cursosService.obtenerNombresCursos());
    }

    @Test
    void obtenerNivelesCursosReturnsTheLevelsOfTheGivenCourse() {
        Mockito.when(cursosRepository.findNivelesCursos("Yoga"))
                .thenReturn(List.of("Principiantes", "Avanzado"));

        Assertions.assertEquals(List.of("Principiantes", "Avanzado"),
                cursosService.obtenerNivelesCursos("Yoga"));
    }

    @Test
    void inscribefDoesNotValidateTheNivel() {
        Mockito.when(detalleCursoRepository.findById(10L)).thenReturn(Optional.empty());
        var before = countSaves();

        Assertions.assertTrue(cursosService.inscribir("Ana", "ana@test.test", "Yoga", "", 10L));

        // NOTE: current behavior: a blank nivel is accepted and the inscription is still saved
        Assertions.assertEquals(1, countSaves() - before);
    }

    @Test
    void inscribefFailsWithNullEmail() {
        Assertions.assertThrows(NullPointerException.class,
                () -> cursosService.inscribir("Ana", null, "Yoga", "Avanzado", 10L));
    }

    @Test
    void obtenecerNivelesCursosIsEmptyForUnknownCourse() {
        Mockito.when(cursosRepository.findNivelesCursos("Missing")).thenReturn(List.of());

        Assertions.assertEquals(0, cursosService.obtenerNivelesCursos("Missing").size());
    }

    private int countSaves() {
        var count = 0;
        for (var invocation : Mockito.mockingDetails(inscritosCursosRepository).getInvocations()) {
            if ("save".equals(invocation.getMethod().getName())) {
                count++;
            }
        }
        return count;
    }

    private InscritosCursos lastSavedInscrito() {
        InscritosCursos last = null;
        for (var invocation : Mockito.mockingDetails(inscritosCursosRepository).getInvocations()) {
            if ("save".equals(invocation.getMethod().getName())) {
                last = invocation.getArgument(0, InscritosCursos.class);
            }
        }
        return last;
    }
}
