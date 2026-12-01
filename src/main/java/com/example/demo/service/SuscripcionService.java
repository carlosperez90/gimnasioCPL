package com.example.demo.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.model.Suscripcion;
import com.example.demo.model.TipoSuscripcion;
import com.example.demo.model.Usuario;
import com.example.demo.repository.SuscripcionRepository;

@Service
public class SuscripcionService {

    private final SuscripcionRepository suscripcionRepository;
    private final UsuarioService usuarioService;
    private final TipoSuscripcionService tipoSuscripcionService;

    public SuscripcionService(SuscripcionRepository suscripcionRepository,
            UsuarioService usuarioService, TipoSuscripcionService tipoSuscripcionService) {
        this.suscripcionRepository = suscripcionRepository;
        this.usuarioService = usuarioService;
        this.tipoSuscripcionService = tipoSuscripcionService;
    }

    
    public void suscribir(Usuario usuario, Long idTipoSus) {
        TipoSuscripcion tipo = tipoSuscripcionService.buscarPorId(idTipoSus);
        Usuario usuarioGuardado = usuarioService.guardar(usuario);

        Suscripcion suscripcion = new Suscripcion();
        suscripcion.setUsuario(usuarioGuardado);
        suscripcion.setTipoSuscripcion(tipo);
        suscripcion.setFechaInicio(LocalDate.now());
        suscripcion.setPrecio(tipo.getPrecio());

        suscripcion.setActivo(true);//activa la suscripcion justo despues de suscribirse
        guardar(suscripcion);
    }

    public Suscripcion guardar(Suscripcion suscripcion) {
        return suscripcionRepository.save(suscripcion);
    }

    public Suscripcion buscarSuscripcionActiva(Usuario usuario) {
    return suscripcionRepository.findByUsuarioAndActivoTrue(usuario)
        .orElseThrow(() -> new RuntimeException("El usuario no tiene suscripción activa"));
  }
}
