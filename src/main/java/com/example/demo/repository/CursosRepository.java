package com.example.demo.repository;
import java.util.List;
import com.example.demo.model.Cursos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.query.Param;

public interface CursosRepository extends JpaRepository<Cursos, Long> {
    boolean existsByNombreIgnoreCaseAndNivelIgnoreCase(String nombre, String nivel);//si existe el curso lo crea

     @Query("SELECT DISTINCT c.nombre FROM Cursos c")
    List<String> findNombresCursos();

    @Query("SELECT DISTINCT c.nivel FROM Cursos c WHERE c.nombre = :nombre")
    List<String> findNivelesCursos(@Param("nombre") String nombre);
}
