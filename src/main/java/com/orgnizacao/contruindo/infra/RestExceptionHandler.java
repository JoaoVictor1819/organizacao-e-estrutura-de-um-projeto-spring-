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
    private ResponseEntity<String> itemNotFounHandler(ItemNotFoundException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Item not found!");
    }

    @ExceptionHandler(ItemException.class)
    private ResponseEntity<String> itemFullErrorHandler(ItemException ex){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Itens is Full!");
    }
}
