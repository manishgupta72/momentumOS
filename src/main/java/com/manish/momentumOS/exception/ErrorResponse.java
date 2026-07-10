package com.manish.momentumOS.exception;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Builder
public class ErrorResponse {

    private boolean success;
    private int status;
    private String message;
    private LocalDateTime timestamp;
    private Map<String,String> errors;

}
