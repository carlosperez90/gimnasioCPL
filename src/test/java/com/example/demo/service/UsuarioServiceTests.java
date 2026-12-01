package com.example.demo.service;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import java.util.Optional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.crypto.password.PasswordEncoder;

public class UsuarioServiceTests {

    private final UsuarioRepository usuarioRepository = Mockito.mock(UsuarioRepository.class);
    private final PasswordEncoder passwordEncoder = Mockito.mock(PasswordEncoder.class);
    private final UsuarioService usuarioService = new UsuarioService(usuarioRepository, passwordEncoder);

    @Test
    void guardarSavesTheGivenUser() {
        var usuario = new Usuario();
        usuario.setPassword("secret");

        Mockito.when(passwordEncoder.encode("secret")).thenReturn("$2y$10$codighash");
        Mockito.when(usuarioRepository.save(usuario)).thenReturn(usuario);

        var saved = usuarioService.guardar(usuario);

        Mockito.verify(usuarioRepository).save(usuario);
        Assertions.assertEquals(usuario, saved);
    }

    @Test
    void guardarStoresTheEncodedPassword() {
        var usuario = new Usuario();
        usuario.setPassword("secret");

        Mockito.when(passwordEncoder.encode("secret")).thenReturn("$2y$10$codighash");

        usuarioService.guardar(usuario);

        Assertions.assertEquals("$2y$10$codighash", usuario.getPassword());
    }

    @Test
    void buscarPorEmailReturnsTheUserFound() {
        var usuario = new Usuario();
        usuario.setEmail("ana@test.test");
        Mockito.when(usuarioRepository.findByEmail("ana@test.test"))
                .thenReturn(Optional.of(usuario));

        Assertions.assertEquals(usuario, usuarioService.buscarPorEmail("ana@test.test"));
    }

    @Test
    void buscarPorEmailThrowsWhenUserNotFound() {
        Mockito.when(usuarioRepository.findByEmail("missing@test.test"))
                .thenReturn(Optional.empty());

        Assertions.assertThrows(RuntimeException.class,
                () -> usuarioService.buscarPorEmail("missing@test.test"));
    }
}
