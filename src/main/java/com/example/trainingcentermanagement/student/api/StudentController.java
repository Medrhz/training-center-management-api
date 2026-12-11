package com.example.trainingcentermanagement.student.api;


import com.example.trainingcentermanagement.common.applicaion.PageResult;
import com.example.trainingcentermanagement.student.api.dto.*;
import com.example.trainingcentermanagement.student.application.CreateStudentService;
import com.example.trainingcentermanagement.student.application.GetStudentService;
import com.example.trainingcentermanagement.student.application.ListStudentService;
import com.example.trainingcentermanagement.student.application.UpdateStudentService;
import com.example.trainingcentermanagement.student.application.command.CreateStudentCommand;
import com.example.trainingcentermanagement.student.application.command.UpdateStudentCommand;
import com.example.trainingcentermanagement.student.domain.Student;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/api/students")
public class StudentController {

   private final CreateStudentService createStudentService;
   private final ListStudentService listStudentService;
   private final GetStudentService getStudentService;
   private final UpdateStudentService updateStudentService;

   public StudentController (CreateStudentService createStudentService,
       ListStudentService listStudentService,
       GetStudentService getStudentService,
       UpdateStudentService updateStudentService) {
      this.createStudentService = createStudentService;
      this.listStudentService = listStudentService;
      this.getStudentService = getStudentService;
      this.updateStudentService = updateStudentService;
   }

   @PostMapping
   public ResponseEntity<CreateStudentResponse> create (@Valid @RequestBody CreateStudentRequest request) {
      CreateStudentCommand createStudentCommand = new CreateStudentCommand(request.fullName(),
          request.email(),
          request.phone());

      Long studentId = createStudentService.execute(createStudentCommand);
      CreateStudentResponse createStudentResponse = new CreateStudentResponse(studentId);
      return ResponseEntity.status(HttpStatus.CREATED).body(createStudentResponse);
   }

   @GetMapping("/{id}")
   public ResponseEntity<StudentResponse> getStudent (@PathVariable Long id) {
      Student student = getStudentService.execution(id);

      StudentResponse studentResponse = new StudentResponse(student.getId(),
          student.getFullName(),
          student.getEmail(),
          student.getPhone(),
          student.getStatus().name());

      return ResponseEntity.ok(studentResponse);
   }

   @GetMapping
   public ResponseEntity<StudentPageResponse> getAllStudent (@RequestParam(defaultValue = "0") @Min(0) int page,
       @RequestParam(defaultValue = "10") @Min(1) int size) {
      PageResult<Student> result = listStudentService.execute(page, size);
      List<StudentResponse> students = result.items().stream().map(student -> new StudentResponse(student.getId(),
          student.getFullName(),
          student.getEmail(),
          student.getPhone(),
          student.getStatus().name())).toList();

      StudentPageResponse studentPageResponse = new StudentPageResponse(students,
          result.page(),
          result.size(),
          result.totalElements(),
          result.totalPages());

      return ResponseEntity.status(HttpStatus.OK).body(studentPageResponse);
   }

   @PutMapping("/{id}")
   public ResponseEntity<StudentResponse> updateStudent (@PathVariable Long id,
       @Valid @RequestBody UpdateStudentRequest updateStudentRequest) {
      UpdateStudentCommand updateStudentCommand = new UpdateStudentCommand(updateStudentRequest.fullName(),
          updateStudentRequest.email(),
          updateStudentRequest.phones());

      Student student = updateStudentService.execute(id, updateStudentCommand);
      StudentResponse studentResponse = new StudentResponse(id,
          student.getFullName(),
          student.getEmail(),
          student.getPhone(),
          student.getStatus().name());
      return ResponseEntity.ok(studentResponse);

   }
}
