package controllers;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.1
 * Descripción: Servlet principal de la aplicación.
 * Muestra la página de inicio con un menú de opciones representadas
 * como botones, y un contador de inicios de sesión si está disponible en el contexto
 */

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet({"/index.html", "/index"})
public class IndexServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // Se obtiene el contador de inicios de sesión desde el contexto
        Integer loginCounter = (Integer) getServletContext().getAttribute("loginCounter");
        if (loginCounter == null) {
            loginCounter = 0;
        }

        resp.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang='es'>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>Menú principal</title>");
            out.println("<link rel='stylesheet' href='" + req.getContextPath() + "/css/styles.css'>");
            out.println("</head>");
            out.println("<body>");

            out.println("<div class='main-container'>");

            // Título principal del index
            out.println("<h1 class='page-title'>Menú principal</h1>");
            out.println("<p class='page-subtitle'>Selecciona una opción para navegar por el sistema</p>");

            // Bloque opcional para mostrar el contador de inicios de sesión
            out.println("<div class='login-counter'>");
            out.println("<strong>Contador de inicios de sesión: " + loginCounter + "</strong>");
            out.println("</div>");

            // Botones de navegación
            out.println("<div class='nav-buttons'>");
            out.println("  <a href='" + req.getContextPath() + "/productos' class='nav-button'>Mostrar productos</a>");
            out.println("  <a href='" + req.getContextPath() + "/login' class='nav-button secondary'>Iniciar sesión</a>");
            out.println("  <a href='" + req.getContextPath() + "/logout' class='nav-button secondary'>Cerrar sesión</a>");
            out.println("  <a href='" + req.getContextPath() + "/ver-carro' class='nav-button'>Ver carrito</a>");
            out.println("</div>");

            out.println("</div>");

            out.println("</body>");
            out.println("</html>");
        }
    }
}
