package services;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.0
 * Descripción: Implementación del servicio de login usando sesiones HTTP.
 * Recupera el nombre de usuario almacenado en la sesión y lo retorna dentro de un Optional.
 */

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import java.util.Optional;

public class LoginServiceSessionImpl implements LoginService {

    @Override
    public Optional<String> getUsername(HttpServletRequest request) {

        // Se obtiene la sesión actual del usuario (se crea si no existe)
        HttpSession session = request.getSession();

        // Se obtiene el atributo "username" previamente guardado en la sesión
        String username = (String) session.getAttribute("username");

        // Si existe un nombre de usuario, se envuelve en un Optional
        if (username != null) {
            return Optional.of(username);
        }

        // Si no hay usuario en sesión, se devuelve un Optional vacío
        return Optional.empty();
    }
}
