package com.example.trainingcentermanagement.student.infra.persistence;

import com.example.trainingcentermanagement.student.domain.Student;

public class StudentPersistenceMapper {
   public StudentEntity toStudentEntity (Student student) {
      return new StudentEntity(student.getFullName(), student.getEmail(), student.getPhone(), student.getStatus());
   }


   public Student toDomain (StudentEntity studentEntity) {
      return Student.reconstitute(studentEntity.getId(),
          studentEntity.getFullName(),
          studentEntity.getEmail(),
          studentEntity.getPhone(),
          studentEntity.getStatus());
   }

   public void updateExisting (Student student, StudentEntity entity) {

      entity.updateProfile(student.getFullName(), student.getEmail(), student.getPhone());
   }
}
