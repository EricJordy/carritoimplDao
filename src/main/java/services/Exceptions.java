package services;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.0
 * Descripción: Excepción personalizada para la capa de servicios.
 * Permite manejar errores específicos con mensajes claros
 */

public class Exceptions extends RuntimeException {

    // Constructor que recibe solo un mensaje de error
    public Exceptions(String mensaje) {
        super(mensaje);
    }

    // Constructor que recibe mensaje y causa original de la excepción
    public Exceptions(String mensaje, Throwable cause) {
        super(mensaje, cause);
    }
}
