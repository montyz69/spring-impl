package com.example.spring1.DTO;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL) // exclude null fields from JSON
public class ApiResponse<T> {

    private String message;
    private Integer status;
    private LocalDateTime timestamp;
    private T data; // generic type for payload (optional)
}
