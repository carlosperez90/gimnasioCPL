package com.example.demo.service;

import java.util.List;
import com.example.demo.model.DetalleCurso;
import com.example.demo.service.DetalleCursosService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class DetalleCursosRestControllerTests {

    private final DetalleCursosService detalleCursosService = Mockito.mock(DetalleCursosService.class);
    private final DetalleCursosRestController restController =
            new DetalleCursosRestController(detalleCursosService);

    @Test
    void obtenerHorariosDelegatesToTheService() {
        var morning = new DetalleCurso();
        morning.setDias("Lunes-Miercoles");
        Mockito.when(detalleCursosService.obtenerHorarios("Yoga", "Avanzado"))
                .thenReturn(List.of(morning));

        var response = restController.obtenerHorarios("Yoga", "Avanzado");

        Assertions.assertEquals(1, response.size());
        Assertions.assertEquals(morning, response.get(0));
        Mockito.verify(detalleCursosService).obtenerHorarios("Yoga", "Avanzado");
    }

    @Test
    void obtenerHorariosPropagatesServiceErrors() {
        Mockito.when(detalleCursosService.obtenerHorarios("Missing", "Missing"))
                .thenThrow(new RuntimeException("boom"));

        Assertions.assertThrows(RuntimeException.class,
                () -> restController.obtenerHorarios("Missing", "Missing"));
    }
}
