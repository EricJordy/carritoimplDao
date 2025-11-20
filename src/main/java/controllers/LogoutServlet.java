package controllers;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.0
 * Descripción: Servlet encargado de cerrar la sesión del usuario.
 */

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import services.LoginService;
import services.LoginServiceSessionImpl;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // Servicio de login para obtener el usuario actualmente autenticado
        LoginService auth = new LoginServiceSessionImpl();
        Optional<String> username = auth.getUsername(req);

        // Si existe un usuario autenticado, se invalida la sesión
        if (username.isPresent()) {
            HttpSession session = req.getSession();
            session.invalidate();
        }

        // Luego de cerrar sesión, se redirige al contexto raíz de la aplicación
        resp.sendRedirect(req.getContextPath());
    }
}
