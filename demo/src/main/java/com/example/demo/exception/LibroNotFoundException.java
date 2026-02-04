package com.example.demo.exception;


public class LibroNotFoundException extends RuntimeException {

    public LibroNotFoundException(String mensaje) {
        super(mensaje);
    }
}