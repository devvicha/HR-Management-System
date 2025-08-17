package com.smartforce.todolist.api.Exceptions;

import com.smartforce.todolist.api.DTO.Response.ErrorResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AppControllerAdvisor {

    @ResponseStatus(value = HttpStatus.BAD_REQUEST)
    @ExceptionHandler({InvalidTaskException.class})
    public ErrorResponseDTO handleInvalidTaskException(Exception ex){

        ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO();
        errorResponseDTO.setMessage("Task is invalid!");

        return errorResponseDTO;
    }


    @ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler({Exception.class})
    public ErrorResponseDTO handleGenericExceptions(Exception ex){

        ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO();
        errorResponseDTO.setMessage("something went wrong " + ex.getMessage());

        return errorResponseDTO;
    }
}
