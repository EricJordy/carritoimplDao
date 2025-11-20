package services;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.0
 * Descripción: Excepción personalizada para errores de la capa JDBC
 */

public class ServiceJdbcException extends RuntimeException {

    // Constructor que recibe un mensaje y la causa original
    public ServiceJdbcException(String message, Throwable cause) {
        super(message, cause);
    }
}
