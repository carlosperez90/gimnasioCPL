package com.example.demo.repository;
import com.example.demo.model.security.Privilege;
import org.springframework.data.jpa.repository.JpaRepository;



public interface PrivilegeRepository extends JpaRepository<Privilege, Long> {
    
    Privilege findByName(String name);
}
