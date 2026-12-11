package com.example.trainingcentermanagement.student.application;

import com.example.trainingcentermanagement.student.application.exception.StudentNotFoundException;
import com.example.trainingcentermanagement.student.application.port.StudentRepository;
import com.example.trainingcentermanagement.student.domain.Student;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GetStudentService {

   private final StudentRepository studentRepository;

   public GetStudentService (StudentRepository studentRepository) {
      this.studentRepository = studentRepository;
   }


   @Transactional(readOnly = true)
   public Student execution (Long id) {
      return studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
   }
}
