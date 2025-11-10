package com.riwicode.afg.domain.repository;

import com.riwicode.afg.domain.model.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentJpaRepository extends StudentRepository, JpaRepository<Student,Long> {

}
