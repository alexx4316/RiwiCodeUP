package com.riwicode.afg.service;

import com.riwicode.afg.domain.repository.IStudentRepository;
import com.riwicode.afg.mapper.StudentMapper;
import com.riwicode.afg.domain.model.entity.Student;
import com.riwicode.afg.infrastructure.exceptions.ResourceNotFoundException;
import com.riwicode.afg.ports.IStudenService;
import com.riwicode.afg.web.dto.request.StudentRequest;
import com.riwicode.afg.web.dto.response.StudentResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class StudentService implements IStudenService {

    private final IStudentRepository studentRepository;
    private final StudentMapper studentMapper;

    // Crear un nuevo estudiante
    @Override
    public StudentResponse create(StudentRequest request){
        Student studentToSave = this.studentMapper.toStudent(request);
        Student savedStudent = this.studentRepository.save(studentToSave);
        return this.studentMapper.toResponse(savedStudent);
    }

    // Traer todos los estudiantes
    @Override
    public List<StudentResponse> getAll(){

        // Traemos todos los estudiantes de nuesta bd students
        return this.studentRepository.findAll()
                .stream()
                .map(this.studentMapper::toResponse)
                .collect(Collectors.toList());
    }

    // Traer un estudiante por su id
    @Override
    public StudentResponse readById(Long id){
        Optional<Student> optionalStudent = this.studentRepository.findById(id);
        Student student = optionalStudent.orElseThrow(() ->
                new ResourceNotFoundException("Student with ID " + id + "  not found")
        );
        return this.studentMapper.toResponse(student);
    }

    // Actualizar un estudiante por su id
    @Override
    public StudentResponse updateById(Long id, StudentRequest request){

        // Obtener el estudiante por su id
        Student studentToUpdate = this.studentRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Student with ID " + id + "  not found")
        );

        // Actualizacion de campos
        studentToUpdate.setName(request.getName());
        studentToUpdate.setEmail(request.getEmail());
        Student updateStudent = this.studentRepository.save(studentToUpdate);
        return this.studentMapper.toResponse(updateStudent);
    }

    // Eliminar un estudiante por su id
    @Override
    public void deleteById(Long id){
        // Obtener el estudiante por su id
        Optional<Student> optionalStudent = this.studentRepository.findById(id);
        Student studentToDelete = optionalStudent.orElseThrow(() ->
                new ResourceNotFoundException("Student with ID " + id + "  not found")
        );
        studentToDelete.setActive(false);
        studentToDelete.setUpdatedAt(LocalDateTime.now());
        this.studentRepository.save(studentToDelete);
    }

}
