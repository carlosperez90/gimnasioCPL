package com.example.demo.repository;
import java.util.List;
import com.example.demo.model.TipoSuscripcion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TipoSuscripcionRepository extends JpaRepository<TipoSuscripcion, Long> {
    boolean existsByNombreIgnoreCase(String nombre);

    @Query("SELECT t.precio FROM TipoSuscripcion t")
  List<Double> findPrecios();
}
