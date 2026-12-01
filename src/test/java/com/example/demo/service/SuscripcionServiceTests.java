package com.example.demo.service;

import java.time.LocalDate;
import java.util.Optional;
import com.example.demo.model.Suscripcion;
import com.example.demo.model.TipoSuscripcion;
import com.example.demo.model.Usuario;
import com.example.demo.repository.SuscripcionRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.MockingDetails;
import org.mockito.Mockito;
import java.util.List;

public class SuscripcionServiceTests {

    private final SuscripcionRepository suscripcionRepository =
            Mockito.mock(SuscripcionRepository.class);
    private final UsuarioService usuarioService = Mockito.mock(UsuarioService.class);
    private final TipoSuscripcionService tipoSuscripcionService =
            Mockito.mock(TipoSuscripcionService.class);
    private final SuscripcionService suscripcionService =
            new SuscripcionService(suscripcionRepository, usuarioService, tipoSuscripcionService);

    @Test
    void suscribirStoresTheNewSuscription() {
        var usuario = new Usuario();
        usuario.setEmail("ana@test.test");
        var tipo = new TipoSuscripcion();
        tipo.setPrecio(84.90);

        Mockito.when(tipoSuscripcionService.buscarPorId(3L)).thenReturn(tipo);
        Mockito.when(usuarioService.guardar(usuario)).thenReturn(usuario);

        suscripcionService.suscribir(usuario, 3L);

        Mockito.verify(tipoSuscripcionService).buscarPorId(3L);
        Mockito.verify(usuarioService).guardar(usuario);

        var invocations = Mockito.mockingDetails(suscripcionRepository).getInvocations();
        Assertions.assertEquals(1, invocations.size());
        var saved = invocations.iterator().next().getArgument(0, Suscripcion.class);

        Assertions.assertEquals(usuario, saved.getUsuario());
        Assertions.assertEquals(tipo, saved.getTipoSuscripcion());
        Assertions.assertEquals(84.90, saved.getPrecio());
        Assertions.assertEquals(LocalDate.now(), saved.getFechaInicio());
        Assertions.assertTrue(saved.isActivo());
    }

    @Test
    void suscribirFailsWhenTheTypeDoesNotExist() {
        Mockito.when(tipoSuscripcionService.buscarPorId(99L))
                .thenThrow(new RuntimeException("no encontrada"));

        Assertions.assertThrows(RuntimeException.class,
                () -> suscripcionService.suscribir(new Usuario(), 99L));
    }

    @Test
    void buscarSuscripcionActivaReturnsTheActiveSuscription() {
        var usuario = new Usuario();
        var suscripcion = new Suscripcion();
        suscripcion.setActivo(true);
        Mockito.when(suscripcionRepository.findByUsuarioAndActivoTrue(usuario))
                .thenReturn(Optional.of(suscripcion));

        Assertions.assertEquals(suscripcion, suscripcionService.buscarSuscripcionActiva(usuario));
    }

    @Test
    void suscribefPropagatesSaveFailures() {
        var tipo = new TipoSuscripcion();
        tipo.setPrecio(24.90);
        Mockito.when(tipoSuscripcionService.buscarPorId(3L)).thenReturn(tipo);
        Mockito.when(usuarioService.guardar(Mockito.any())).thenReturn(new Usuario());
        Mockito.when(suscripcionRepository.save(Mockito.any()))
                .thenThrow(new RuntimeException("save failed"));

        Assertions.assertThrows(RuntimeException.class,
                () -> suscripcionService.suscribir(new Usuario(), 3L));
    }

    @Test
    void suscribefDoesNotGuardAgainstAlreadyActiveSuscription() {
        var usuario = new Usuario();
        var tipo = new TipoSuscripcion();
        Mockito.when(tipoSuscripcionService.buscarPorId(3L)).thenReturn(tipo);
        Mockito.when(usuarioService.guardar(usuario)).thenReturn(usuario);
        Mockito.when(suscripcionRepository.findByUsuarioAndActivoTrue(usuario))
                .thenReturn(Optional.of(new Suscripcion()));

        var before = Mockito.mockingDetails(suscripcionRepository).getInvocations().size();
        suscripcionService.suscribir(usuario, 3L);

        // NOTE: current behavior: a second active suscription is saved without any guard
        Assertions.assertEquals(1, Mockito.mockingDetails(suscripcionRepository).getInvocations().size() - before);
    }

    @Test
    void buscarSuscripcionActivaThrowsWhenThereIsNoActiveSuscription() {
        var usuario = new Usuario();
        Mockito.when(suscripcionRepository.findByUsuarioAndActivoTrue(usuario))
                .thenReturn(Optional.empty());

        Assertions.assertThrows(RuntimeException.class,
                () -> suscripcionService.buscarSuscripcionActiva(usuario));
    }
}
