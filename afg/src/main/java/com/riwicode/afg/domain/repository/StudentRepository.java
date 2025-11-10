package com.riwicode.afg.domain.repository;

import com.riwicode.afg.domain.model.entity.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepository {

    Student save(Student student); // Crear y Actualizar
    Optional<Student> findById(Long id);
    List<Student> findAll();
    void deleteById(Long id);
}
