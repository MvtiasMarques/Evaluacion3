package com.colegio.practicas.exception;

/**
 * Excepcion para operaciones no autorizadas
 */
public class UnauthorizedException extends RuntimeException {
    
    public UnauthorizedException(String message) {
        super(message);
    }
}
