package com.example.demo.repository;

import com.example.demo.model.Gimnasio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GimnasioRepository extends JpaRepository<Gimnasio, Long> {
}
