package com.example.trainingcentermanagement.student.application.port;

import com.example.trainingcentermanagement.common.applicaion.PageResult;
import com.example.trainingcentermanagement.student.domain.Student;

import java.util.Optional;

public interface StudentRepository {
   Long save (Student student);

   Optional<Student> findById (Long id);

   PageResult<Student> findAll (int page, int size);

   void update (Student student);

}
