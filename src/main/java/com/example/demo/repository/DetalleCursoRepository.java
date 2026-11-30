package com.example.demo.repository;
import java.util.List;
import com.example.demo.model.DetalleCurso;
import java.time.LocalTime;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DetalleCursoRepository extends JpaRepository<DetalleCurso, Long> {
    boolean existsByCursoIsNullAndDiasIgnoreCaseAndHorasAndDuracionHoras(
            String dias, LocalTime horas, int duracionHoras);

    @Query("SELECT d FROM DetalleCurso d WHERE d.curso.nombre = :nombre AND d.curso.nivel = :nivel")
    List<DetalleCurso> findHorarios(
            @Param("nombre") String nombre,
            @Param("nivel") String nivel);
}
