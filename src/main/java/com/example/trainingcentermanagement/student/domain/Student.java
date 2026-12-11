package com.example.trainingcentermanagement.student.domain;

import com.example.trainingcentermanagement.student.domain.exception.InvalidStudentException;
import lombok.Getter;

import java.util.Objects;

@Getter
public class Student {

   private Long id;
   private String fullName;
   private String email;
   private String phone;
   private StudentStatus status;


   private Student (String fullName, String email, String phone, StudentStatus initialStatus) {
      this.fullName = fullName;
      this.email = email;
      this.phone = phone;
      this.status = initialStatus;
   }

   public static Student reconstitute (Long id, String fullName, String email, String phone, StudentStatus status) {
      if (id == null || id <= 0) {
         throw new InvalidStudentException("Invalid student id");
      }

      Student student = Student.create(fullName, email, phone, status);
      student.id = id;

      return student;
   }

   public static Student create (String fullName, String email, String phone, StudentStatus initialStatus) {
      if (fullName == null || fullName.isBlank()) {
         throw new InvalidStudentException("Full name is required");
      }
      if (email == null || email.isBlank()) {
         throw new InvalidStudentException("Email is required");
      }
      Objects.requireNonNull(initialStatus, "Initial Status is required");
      return new Student(fullName, email, phone, initialStatus);
   }

   public void updateProfile (String fullName, String email, String phone) {
      if (fullName == null || fullName.isBlank()) {
         throw new InvalidStudentException("Full name is required");
      }
      if (email == null || email.isBlank()) {
         throw new InvalidStudentException("Email is required");
      }
      this.fullName = fullName.trim();
      this.email = email.trim();
      this.phone = phone;
   }

   public void active () {
      this.status = StudentStatus.ACTIVE;
   }

   public void deactivate () {
      this.status = StudentStatus.INACTIVE;
   }
}
