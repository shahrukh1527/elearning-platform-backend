package com.apexon.upskill.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
//@NoArgsConstructor
@Builder
//@AllArgsConstructor
public class ErrorResponse {
    private LocalDateTime timestamp;
    private String errorMessage;
}
