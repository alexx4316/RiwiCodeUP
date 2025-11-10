package com.riwicode.afg.domain.repository;

import com.riwicode.afg.domain.model.entity.Student;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
@Profile("dev")
public class StudentInMemoryRepository implements StudentRepository{

    private final Map<Long, Student> students = new HashMap<>();
    private long nextId = 1;

    @Override
    public Student save(Student student) {
        if (student.getId() == null){
            student.setId(nextId++);
        }
        this.students.put(student.getId(), student);
        return student;
    }

    @Override
    public Optional<Student> findById(Long id) {
        return Optional.ofNullable(this.students.get(id));
    }

    @Override
    public List<Student> findAll() {
        return this.students.values().stream().toList();
    }

    @Override
    public void deleteById(Long id) {
        this.students.remove(id);
    }
}
