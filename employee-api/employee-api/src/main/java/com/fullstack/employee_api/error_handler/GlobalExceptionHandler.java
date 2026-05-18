package com.fullstack.employee_api.error_handler;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            MethodArgumentNotValidException.class
    )
    @ResponseStatus(
            HttpStatus.BAD_REQUEST
    )
    public Map<String, String> handleValidationException(MethodArgumentNotValidException ex){
        Map<String, String> errMap = new HashMap<>();
        ex
                .getBindingResult()
                .getFieldErrors()
                .forEach(err->{
                    errMap.put(
                            err.getField(),
                            err.getDefaultMessage()
                    );
                });

        return errMap;
    }
}
