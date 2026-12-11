package com.example.trainingcentermanagement.student.infra.persistence;


import com.example.trainingcentermanagement.student.domain.StudentStatus;
import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Table(name = "students")
@Getter
public class StudentEntity {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   @Column(name = "full_name", nullable = false)
   private String fullName;
   @Column(nullable = false)
   private String email;
   @Column
   private String phone;
   @Enumerated(EnumType.STRING)
   private StudentStatus status;

   public StudentEntity (String fullName, String email, String phone, StudentStatus status) {
      this.fullName = fullName;
      this.email = email;
      this.phone = phone;
      this.status = status;
   }

   protected StudentEntity () { }

   public void updateProfile (String fullName, String email, String phone) {
      this.fullName = fullName;
      this.email = email;
      this.phone = phone;
   }

}
