package com.example.trainingcentermanagement.student.application.exception;

public class StudentNotFoundException extends RuntimeException {
   public StudentNotFoundException (Long id) {
      super("student with ID " + id + " not found");
   }
}
