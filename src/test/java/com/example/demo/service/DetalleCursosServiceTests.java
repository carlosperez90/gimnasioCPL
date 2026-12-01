package com.example.demo.service;

import java.util.Optional;
import java.util.List;
import java.time.LocalTime;
import com.example.demo.model.DetalleCurso;
import com.example.demo.repository.DetalleCursoRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class DetalleCursosServiceTests {

    private final DetalleCursoRepository detalleCursosRepository =
            Mockito.mock(DetalleCursoRepository.class);
    private final DetalleCursosService detalleCursosService =
            new DetalleCursosService(detalleCursosRepository);

    @Test
    void buscarPorIdReturnsTheHorarioFound() {
        var horario = new DetalleCurso();
        Mockito.when(detalleCursosRepository.findById(10L)).thenReturn(Optional.of(horario));

        Assertions.assertEquals(horario, detalleCursosService.buscarPorId(10L));
    }

    @Test
    void buscarPorIdThrowsWhenTheHorarioIsNotFound() {
        Mockito.when(detalleCursosRepository.findById(99L)).thenReturn(Optional.empty());

        Assertions.assertThrows(RuntimeException.class,
                () -> detalleCursosService.buscarPorId(99L));
    }

    @Test
    void obtenerHorariosReturnsWhatTheRepositoryFinds() {
        var morning = new DetalleCurso();
        morning.setHoras(LocalTime.parse("16:00"));
        morning.setDuracionHoras(1);
        morning.setDias("Lunes-Miercoles");
        morning.setCupo(15);
        Mockito.when(detalleCursosRepository.findHorarios("Yoga", "Avanzado"))
                .thenReturn(List.of(morning));

        var found = detalleCursosService.obtenerHorarios("Yoga", "Avanzado");

        Assertions.assertEquals(1, found.size());
        Assertions.assertEquals(morning, found.get(0));
        Assertions.assertEquals("Lunes-Miercoles", found.get(0).getDias());
        Assertions.assertEquals(LocalTime.parse("16:00"), found.get(0).getHoras());
    }

    @Test
    void obtenerHorariosReturnsEmptyListWhenNothingMatches() {
        Mockito.when(detalleCursosRepository.findHorarios("Missing", "Missing"))
                .thenReturn(List.of());

        Assertions.assertEquals(0, detalleCursosService.obtenerHorarios("Missing", "Missing").size());
    }
}
