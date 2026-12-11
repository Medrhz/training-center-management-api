package com.example.trainingcentermanagement.student.infra.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentSpringDataRepository extends JpaRepository<StudentEntity, Long> {

}
