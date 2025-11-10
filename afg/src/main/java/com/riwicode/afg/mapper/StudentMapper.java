package com.riwicode.afg.mapper;

import com.riwicode.afg.domain.model.entity.Student;
import com.riwicode.afg.web.dto.request.StudentRequest;
import com.riwicode.afg.web.dto.response.StudentResponse;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    // Convertimos el dto request en una entidad
    public Student toStudent(StudentRequest request){

        // Creamos una nueva instancia de estudiante
        Student student = new Student();

        // Copiamos los datos del dto a la nueva entidad
        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setActive(true);
        return student;
    }

    // Convertimos la entidad en un ddto de respuesta para leer y responder
    public StudentResponse toResponse(Student entity){

        // Nueva instancia de respuesta
        StudentResponse response = new StudentResponse();

        // Mapeo de datos
        response.setId(entity.getId());
        response.setName(entity.getName());
        response.setEmail(entity.getEmail());
        response.setActive(entity.getActive());
        response.setCreatedAt(entity.getCreatedAt());
        response.setUpdatedAt(entity.getUpdatedAt());
        return response;
    }
}
