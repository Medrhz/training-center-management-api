package com.example.trainingcentermanagement.student.infra.persistence;

import com.example.trainingcentermanagement.common.applicaion.PageResult;
import com.example.trainingcentermanagement.student.application.exception.StudentNotFoundException;
import com.example.trainingcentermanagement.student.application.port.StudentRepository;
import com.example.trainingcentermanagement.student.domain.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class StudentRepositoryAdapter implements StudentRepository {

   private final StudentSpringDataRepository studentSpringDataRepository;
   private final StudentPersistenceMapper studentPersistenceMapper;

   public StudentRepositoryAdapter (StudentSpringDataRepository studentSpringDataRepository) {
      this.studentSpringDataRepository = studentSpringDataRepository;
      this.studentPersistenceMapper = new StudentPersistenceMapper();
   }

   @Override
   public Long save (Student student) {
      StudentEntity studentEntity = studentPersistenceMapper.toStudentEntity(student);
      StudentEntity savedStudent = studentSpringDataRepository.save(studentEntity);
      return savedStudent.getId();
   }

   @Override
   public Optional<Student> findById (Long id) {
      Optional<Student> student = studentSpringDataRepository.findById(id).map(studentPersistenceMapper::toDomain);
      return student;
   }

   @Override
   public PageResult<Student> findAll (int page, int size) {
      Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "id"));
      Page<StudentEntity> result = studentSpringDataRepository.findAll(pageable);
      Page<Student> studentResult = result.map(studentPersistenceMapper::toDomain);
      return new PageResult<>(studentResult.getContent(),
          result.getNumber(),
          result.getSize(),
          result.getTotalElements(),
          result.getTotalPages());
   }

   @Override
   public void update (Student student) {
      StudentEntity studentEntity = studentSpringDataRepository
          .findById(student.getId())
          .orElseThrow(() -> new StudentNotFoundException(student.getId()));
      studentPersistenceMapper.updateExisting(student, studentEntity);
      studentSpringDataRepository.save(studentEntity);
   }
}
