package com.riwicode.afg.ports;

import com.riwicode.afg.web.dto.request.StudentRequest;
import com.riwicode.afg.web.dto.response.StudentResponse;

import java.util.List;

public interface IStudenService {
    StudentResponse create(StudentRequest request);
    List<StudentResponse> getAll();
    StudentResponse readById(Long id);
    StudentResponse updateById(Long id, StudentRequest request);
    void deleteById(Long id);

}
