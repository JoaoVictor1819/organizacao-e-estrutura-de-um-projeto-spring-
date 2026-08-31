package com.orgnizacao.contruindo.infra;


import com.orgnizacao.contruindo.exception.ItemException;
import com.orgnizacao.contruindo.exception.ItemNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@ControllerAdvice
public class RestExceptionHandler extends ResponseEntityExceptionHandler {


    @ExceptionHandler(ItemNotFoundException.class)
    private ResponseEntity<RestErrorMenssage> itemNotFounHandler(ItemNotFoundException ex){
        RestErrorMenssage tratamentoResponse = new RestErrorMenssage(HttpStatus.NOT_FOUND,ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(tratamentoResponse);
    }

    @ExceptionHandler(ItemException.class)
    private ResponseEntity<RestErrorMenssage> itemFullErrorHandler(ItemException ex){
        RestErrorMenssage tratamentoResponse = new RestErrorMenssage(HttpStatus.INTERNAL_SERVER_ERROR,ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(tratamentoResponse);
    }

    @ExceptionHandler(RuntimeException.class)
    private ResponseEntity<RestErrorMenssage> rumtimeErrorHandler(RuntimeException ex){
        RestErrorMenssage tratamentoResponse = new RestErrorMenssage(HttpStatus.INTERNAL_SERVER_ERROR,ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(tratamentoResponse);
    }

    @ExceptionHandler(Exception.class)
    private ResponseEntity<RestErrorMenssage> exceptionHandler(Exception ex){
        RestErrorMenssage tratamentoResponse = new RestErrorMenssage(HttpStatus.INTERNAL_SERVER_ERROR,ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(tratamentoResponse);
    }
}
