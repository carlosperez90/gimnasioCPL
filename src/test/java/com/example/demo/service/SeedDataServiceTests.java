package com.example.demo.service;

import java.io.IOException;
import java.time.LocalTime;
import com.example.demo.repository.CursosRepository;
import com.example.demo.repository.DetalleCursoRepository;
import com.example.demo.repository.TipoSuscripcionRepository;
import com.example.demo.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.ApplicationArguments;

public class SeedDataServiceTests {

    private final UsuarioRepository usuarios = Mockito.mock(UsuarioRepository.class);
    private final CursosRepository cursos = Mockito.mock(CursosRepository.class);
    private final DetalleCursoRepository detalles = Mockito.mock(DetalleCursoRepository.class);
    private final TipoSuscripcionRepository tiposSuscripcion =
            Mockito.mock(TipoSuscripcionRepository.class);
    private final SeedDataService seedDataService =
            new SeedDataService(usuarios, cursos, detalles, tiposSuscripcion);

    @Test
    void seedLoadsEveryRowOfTheSeedCsvs() throws IOException {
        var args = Mockito.mock(ApplicationArguments.class);

        seedDataService.run(args);

        Mockito.verify(usuarios, Mockito.times(5)).save(Mockito.any());
        Mockito.verify(cursos, Mockito.times(6)).save(Mockito.any());
        Mockito.verify(detalles, Mockito.times(6)).save(Mockito.any());
        Mockito.verify(tiposSuscripcion, Mockito.times(4)).save(Mockito.any());
    }

    @Test
    void seedSkipsRowsThatAlreadyExist() throws IOException {
        var args = Mockito.mock(ApplicationArguments.class);

        Mockito.when(usuarios.existsByEmailIgnoreCase(Mockito.anyString())).thenReturn(true);
        Mockito.when(cursos.existsByNombreIgnoreCaseAndNivelIgnoreCase(Mockito.anyString(),
                Mockito.anyString())).thenReturn(true);
        Mockito.when(tiposSuscripcion.existsByNombreIgnoreCase(Mockito.anyString()))
                .thenReturn(true);
        Mockito.when(detalles.existsByCursoIsNullAndDiasIgnoreCaseAndHorasAndDuracionHoras(
                Mockito.anyString(), Mockito.any(LocalTime.class), Mockito.anyInt())).thenReturn(true);

        seedDataService.run(args);

        Mockito.verify(usuarios, Mockito.never()).save(Mockito.any());
        Mockito.verify(cursos, Mockito.never()).save(Mockito.any());
        Mockito.verify(detalles, Mockito.never()).save(Mockito.any());
        Mockito.verify(tiposSuscripcion, Mockito.never()).save(Mockito.any());
        Mockito.verify(usuarios, Mockito.times(5))
                .completarPasswordDePrueba(Mockito.anyString(), Mockito.anyString());
    }
}
