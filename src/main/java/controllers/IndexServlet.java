package controllers;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.0
 * Descripción: Servlet principal de la aplicación.
 * Muestra la página de inicio con un contador de inicios de sesión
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

        // Se obtiene el contador de inicios de sesión almacenado en el contexto de la aplicación
        Integer loginCounter = (Integer) getServletContext().getAttribute("loginCounter");
        if (loginCounter == null) {
            // Si no existe aún, se inicializa en 0
            loginCounter = 0;
        }

        // Se configura el tipo de contenido de la respuesta como HTML con codificación UTF-8
        resp.setContentType("text/html;charset=UTF-8");

        // Se construye la respuesta HTML manualmente usando PrintWriter
        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang='es'>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>Cabeceras Http</title>");
            // Se enlaza la hoja de estilos CSS para aplicar los estilos globales
            out.println("<link rel='stylesheet' href='" + req.getContextPath() + "/css/styles.css'>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h3>Manejo de cookies Http</h3>");

            // Bloque visual para mostrar el contador de inicios de sesión
            out.println("<div style='background-color: #f0f0f0; padding: 10px; margin-bottom: 20px;'>");
            out.println("<strong>Contador de inicios de sesión: " + loginCounter + "</strong>");
            out.println("</div>");

            // Lista de enlaces a las funcionalidades principales
            out.println("<ul>");
            out.println("<li><a href='productos'>mostrar productos html</a></li>");
            out.println("<br>");
            out.println("<li><a href='login'>login</a></li>");
            out.println("<br>");
            out.println("<li><a href='logout'>logout</a></li>");
            out.println("<br>");
            out.println("<li><a href='ver-carro'>ver carro</a></li>");
            out.println("</ul>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}
