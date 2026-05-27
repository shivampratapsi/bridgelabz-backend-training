package com.review.enterprisetaskmanagement.exception;

import com.review.enterprisetaskmanagement.dto.response.ResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseDTO> exception(Exception exception){
        ResponseDTO responseDTO= new ResponseDTO( exception.getMessage(),null);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseDTO);
    }

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<ResponseDTO> employeeNotFoundException(EmployeeNotFoundException eenf){
        ResponseDTO responseDTO= new ResponseDTO(eenf.getMessage(), null);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseDTO);

    }
    @ExceptionHandler(EmployeeOverloadedException.class)
    public ResponseEntity<ResponseDTO> employeeOverloadedException(EmployeeOverloadedException eoe){
        ResponseDTO responseDTO= new ResponseDTO(eoe.getMessage(),null);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseDTO);
    }



}
