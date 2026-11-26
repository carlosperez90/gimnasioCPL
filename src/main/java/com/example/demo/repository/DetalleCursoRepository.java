package com.example.demo.repository;

import com.example.demo.model.DetalleCurso;
import java.time.LocalTime;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetalleCursoRepository extends JpaRepository<DetalleCurso, Long> {
    boolean existsByCursoIsNullAndDiasIgnoreCaseAndHorasAndDuracionHoras(
            String dias, LocalTime horas, int duracionHoras);
}
