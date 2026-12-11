package com.example.trainingcentermanagement.common.api.error;


import com.example.trainingcentermanagement.student.application.exception.StudentNotFoundException;
import com.example.trainingcentermanagement.student.domain.exception.InvalidStudentException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {


   @ExceptionHandler(MethodArgumentNotValidException.class)
   public ResponseEntity<ApiErrorResponse> handleValidationException (MethodArgumentNotValidException exception) {
      Map<String, String> errors = new LinkedHashMap<>();
      for (FieldError error : exception.getBindingResult().getFieldErrors()) {
         errors.put(error.getField(), error.getDefaultMessage() != null ? error.getDefaultMessage() : "invalid value");
      }

      ApiErrorResponse apiErrorResponse = new ApiErrorResponse(400, "failed validation", errors);
      return ResponseEntity.badRequest().body(apiErrorResponse);
   }

   @ExceptionHandler(InvalidStudentException.class)
   public ResponseEntity<ApiErrorResponse> handleInvalidStudentException (InvalidStudentException exception) {
      ApiErrorResponse apiErrorResponse = new ApiErrorResponse(400, exception.getMessage(), Map.of());
      return ResponseEntity.badRequest().body(apiErrorResponse);
   }

   @ExceptionHandler(StudentNotFoundException.class)
   public ResponseEntity<ApiErrorResponse> handleStudentNotFoundException (StudentNotFoundException exception) {
      ApiErrorResponse apiErrorResponse = new ApiErrorResponse(404, exception.getMessage(), Map.of());
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiErrorResponse);
   }

   @ExceptionHandler(HandlerMethodValidationException.class)
   public ResponseEntity<ApiErrorResponse> handleMethodValidation (HandlerMethodValidationException exception) {
      ApiErrorResponse apiErrorResponse = new ApiErrorResponse(400, "Request parameter validation failed", Map.of());
      return ResponseEntity.badRequest().body(apiErrorResponse);
   }

}
