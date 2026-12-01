package com.example.demo.repository;

import com.example.demo.model.Suscripcion;
import java.util.Optional;
import com.example.demo.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SuscripcionRepository extends JpaRepository<Suscripcion, Long> {
    Optional<Suscripcion> findByUsuarioAndActivoTrue(Usuario usuario);
}
