package com.example.demo.Controller;

import java.util.List;
import com.example.demo.service.CursosService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class CursosRestControllerTests {

    private final CursosService cursosService = Mockito.mock(CursosService.class);
    private final CursosRestController restController = new CursosRestController(cursosService);

    @Test
    void obtenerNivelesDelegatesToTheService() {
        Mockito.when(cursosService.obtenerNivelesCursos("Boxeo"))
                .thenReturn(List.of("Infantil", "Adultos"));

        var response = restController.obtenerNiveles("Boxeo");

        Assertions.assertEquals(List.of("Infantil", "Adultos"), response);
        Mockito.verify(cursosService).obtenerNivelesCursos("Boxeo");
    }

    @Test
    void obtenerNivelesReturnsEmptyListForUnknownCourse() {
        Mockito.when(cursosService.obtenerNivelesCursos("Missing"))
                .thenReturn(List.of());

        Assertions.assertEquals(0, restController.obtenerNiveles("Missing").size());
    }
}
