package com.riwicode.afg.web.controller;

import com.riwicode.afg.ports.IStudenService;
import com.riwicode.afg.web.dto.request.StudentRequest;
import com.riwicode.afg.web.dto.response.StudentResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
@AllArgsConstructor
public class StudentController {

    private final IStudenService studentService;

    // Crear un estudiante
    @PostMapping
    public ResponseEntity<StudentResponse> create(@Valid @RequestBody StudentRequest request){
        StudentResponse response = this.studentService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Obtener todos los estudiantes
    @GetMapping
    public ResponseEntity<List<StudentResponse>> getAll(){
        return ResponseEntity.ok(this.studentService.getAll());
    }

    // Obtener estudiante por id
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getById(@PathVariable Long id){
    StudentResponse response = this.studentService.readById(id);
    return ResponseEntity.ok(response);
    }

    // Actualizar un estudiante
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> update(@PathVariable Long id, @Valid @RequestBody StudentRequest request){
        StudentResponse response = this.studentService.updateById(id, request);
        return ResponseEntity.ok(response);
    }

    // Eliminamos un estudiante
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        this.studentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
