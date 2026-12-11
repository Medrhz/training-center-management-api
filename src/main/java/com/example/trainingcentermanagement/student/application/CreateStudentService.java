package com.example.trainingcentermanagement.student.application;

import com.example.trainingcentermanagement.student.application.command.CreateStudentCommand;
import com.example.trainingcentermanagement.student.application.port.StudentRepository;
import com.example.trainingcentermanagement.student.domain.Student;
import com.example.trainingcentermanagement.student.domain.StudentStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateStudentService {
   private final StudentRepository studentRepository;

   public CreateStudentService (StudentRepository studentRepository) {
      this.studentRepository = studentRepository;
   }

   @Transactional
   public Long execute (CreateStudentCommand command) {
      StudentStatus initialStatus = StudentStatus.ACTIVE;

      Student student = Student.create(command.fullName(), command.email(), command.phone(), initialStatus);
      return studentRepository.save(student);
   }

}
