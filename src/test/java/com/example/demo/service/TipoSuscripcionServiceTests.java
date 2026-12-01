package com.example.demo.service;

import java.util.List;
import com.example.demo.model.TipoSuscripcion;
import com.example.demo.repository.TipoSuscripcionRepository;
import java.util.Optional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class TipoSuscripcionServiceTests {

    private final TipoSuscripcionRepository tipoSuscripcionRepository =
            Mockito.mock(TipoSuscripcionRepository.class);
    private final TipoSuscripcionService tipoSuscripcionService =
            new TipoSuscripcionService(tipoSuscripcionRepository);

    @Test
    void obtenerTiposSuscripcionReturnsEverythingTheRepositoryFinds() {
        var basica = new TipoSuscripcion();
        basica.setNombre("Básica mensual");
        var completa = new TipoSuscripcion();
        completa.setNombre("Completa trimestral");

        Mockito.when(tipoSuscripcionRepository.findAll())
                .thenReturn(List.of(basica, completa));

        Assertions.assertEquals(List.of(basica, completa), tipoSuscripcionService.obtenerTiposSuscripcion());
    }

    @Test
    void obtenerPreciosReturnsThePricesFromTheRepository() {
        Mockito.when(tipoSuscripcionRepository.findPrecios())
                .thenReturn(List.of(24.90, 84.90));

        Assertions.assertEquals(List.of(24.90, 84.90), tipoSuscripcionService.obtenerPrecios());
    }

    @Test
    void obtenerTiposSuscripcionIsEmptyWhenTheRepositoryIsEmpty() {
        Mockito.when(tipoSuscripcionRepository.findAll()).thenReturn(List.of());

        Assertions.assertEquals(0, tipoSuscripcionService.obtenerTiposSuscripcion().size());
    }

    @Test
    void obtenerPreciosIsEmptyWhenTheRepositoryHasNoPrices() {
        Mockito.when(tipoSuscripcionRepository.findPrecios()).thenReturn(List.of());

        Assertions.assertEquals(0, tipoSuscripcionService.obtenerPrecios().size());
    }

    @Test
    void buscarPorIdReturnsTheTypeFound() {
        var tipo = new TipoSuscripcion();
        tipo.setId(3L);
        tipo.setPrecio(84.90);
        Mockito.when(tipoSuscripcionRepository.findById(3L))
                .thenReturn(Optional.of(tipo));

        var found = tipoSuscripcionService.buscarPorId(3L);

        Assertions.assertEquals(tipo, found);
        Assertions.assertEquals(84.90, found.getPrecio());
    }

    @Test
    void buscarPorIdThrowsWhenTheTypeIsNotFound() {
        Mockito.when(tipoSuscripcionRepository.findById(99L))
                .thenReturn(Optional.empty());

        Assertions.assertThrows(RuntimeException.class,
                () -> tipoSuscripcionService.buscarPorId(99L));
    }
}
