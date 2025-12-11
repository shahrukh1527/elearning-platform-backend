package com.apexon.upskill.exception;

import com.apexon.upskill.client.TopicNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;
import java.util.Arrays;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex){

        ErrorResponse build = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .errorMessage(ex.getMessage())
                .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(build);
    }

    @ExceptionHandler(TopicNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleTopicNotFoundException(TopicNotFoundException ex){
        ErrorResponse build = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .errorMessage(ex.getMessage())
                .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(build);
    }

    @ExceptionHandler(InsufficientQuestionsException.class)
    public ResponseEntity<ErrorResponse> handleInsufficientQuestionsException(InsufficientQuestionsException ex){
        ErrorResponse build = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .errorMessage(ex.getMessage())
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(build);
    }

    @ExceptionHandler(InvalidOptionException.class)
    public ResponseEntity<ErrorResponse> handleInvalidOptions(Exception ex){

        ErrorResponse build = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .errorMessage(ex.getMessage())
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(build);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleEnumConversionError(MethodArgumentTypeMismatchException ex) {
        String message = getErrorMessage(ex);
        ErrorResponse build = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .errorMessage(message)
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(build);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> defaultHandler(Exception ex){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: "+ex.getMessage());
    }

    private static String getErrorMessage(MethodArgumentTypeMismatchException ex) {
        String message ="Invalid parameter value.";
        if (ex.getRequiredType() != null && ex.getRequiredType().isEnum()) {
            Class<?> enumType = ex.getRequiredType();
            Object[] allowedValues = enumType.getEnumConstants();
            message = String.format(
                    "Invalid value '%s' for parameter '%s'. Allowed values are: %s",
                    ex.getValue(),
                    ex.getName(),
                    Arrays.toString(allowedValues)
            );
        }
        return message;
    }
}
