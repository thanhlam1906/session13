package com.example.session13.model.dto.response;

import lombok.*;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiDataResponse <T> {
    private boolean success;
    private String message;
    private T data;
    private HttpStatus httpStatus;
}
