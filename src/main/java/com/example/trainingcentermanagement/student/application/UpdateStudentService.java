package com.example.trainingcentermanagement.student.application;

import com.example.trainingcentermanagement.student.application.command.UpdateStudentCommand;
import com.example.trainingcentermanagement.student.application.exception.StudentNotFoundException;
import com.example.trainingcentermanagement.student.application.port.StudentRepository;
import com.example.trainingcentermanagement.student.domain.Student;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UpdateStudentService {
   private final StudentRepository studentRepository;

   public UpdateStudentService (StudentRepository studentRepository) {
      this.studentRepository = studentRepository;
   }

   @Transactional
   public Student execute (Long id, UpdateStudentCommand updateStudentCommand) {
      Student student = studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
      student.updateProfile(updateStudentCommand.fullName(),
          updateStudentCommand.email(),
          updateStudentCommand.phone());
      studentRepository.update(student);
      return student;
   }
}
