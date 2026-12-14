package com.venom.http_request_demo.exception;

import jakarta.servlet.ServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(ContentNotFoundException.class)
    public ProblemDetail contentNotFoundHandler(ContentNotFoundException ex, ServletRequest request){
        log.warn("Requested Content not found");
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problem.setTitle("Content Not Found");
        return problem;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail contentNotFoundHandler(MethodArgumentNotValidException ex, ServletRequest request){
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Validation Failed");
        problem.setTitle("Validation failed for request");
        List<String> list = ex.getBindingResult().getFieldErrors().stream().map(x -> x.getField() + ": " +
                x.getDefaultMessage()).toList();
        problem.setProperty("errors", list);
        return problem;
    }
}
