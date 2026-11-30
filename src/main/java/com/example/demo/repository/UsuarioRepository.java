package com.example.demo.repository;

import com.example.demo.model.Usuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCase(String email);

    @Modifying
    @Query("""
            update Usuario u set u.password = :password
            where lower(u.email) = lower(:email)
              and (u.password is null or u.password = '')
            """)
    int completarPasswordDePrueba(@Param("email") String email, @Param("password") String password);

    Optional<Usuario> findByEmail(String email);
}
