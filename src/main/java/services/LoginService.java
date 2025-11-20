package services;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.0
 * Descripción: Interfaz para servicios de autenticación.
 * Define el contrato para obtener el nombre de usuario desde una petición HTTP.
 */

import jakarta.servlet.http.HttpServletRequest;

import java.util.Optional;

public interface LoginService {

    // Método para obtener el nombre de usuario autenticado (si existe)
    Optional<String> getUsername(HttpServletRequest request);
}
