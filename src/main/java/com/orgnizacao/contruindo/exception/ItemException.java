package com.orgnizacao.contruindo.exception;

public class ItemException extends RuntimeException{

    public ItemException() {
        super("Item esta lotado");
    }

    public ItemException(String message) {
        super(message);
    }
}
