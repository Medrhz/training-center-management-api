package com.example.trainingcentermanagement.student.application;

import com.example.trainingcentermanagement.common.applicaion.PageResult;
import com.example.trainingcentermanagement.student.application.port.StudentRepository;
import com.example.trainingcentermanagement.student.domain.Student;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ListStudentService {

   private final StudentRepository studentRepository;

   public ListStudentService (StudentRepository studentRepository) {
      this.studentRepository = studentRepository;
   }

   @Transactional(readOnly = true)
   public PageResult<Student> execute (int page, int size) {
      return studentRepository.findAll(page, size);
   }
}
