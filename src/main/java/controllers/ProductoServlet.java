package controllers;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.1
 * Descripción: Servlet encargado de mostrar el listado de productos.
 * Presenta un título claro y, si el usuario está autenticado
 * un saludo bien posicionado, además de la tabla de productos.
 */

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Producto;
import services.LoginService;
import services.LoginServiceSessionImpl;
import services.ProductoServices;
import services.ProductosServicesImpl;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Optional;

@WebServlet({"/productos.html", "/productos"})
public class ProductoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // Servicio de productos puede ser el simulado o el JDBC, según tu configuración
        ProductoServices service = new ProductosServicesImpl();
        List<Producto> productos = service.listar();

        // Servicio de login para conocer si hay un usuario autenticado
        LoginService auth = new LoginServiceSessionImpl();
        Optional<String> usernameOptional = auth.getUsername(req);

        resp.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = resp.getWriter()) {

            out.println("<!DOCTYPE html>");
            out.println("<html lang='es'>");
            out.println("<head>");
            out.println("<meta charset='utf-8'>");
            out.println("<title>Listado de Productos</title>");
            out.println("<link rel='stylesheet' href='" + req.getContextPath() + "/css/styles.css'>");
            out.println("</head>");
            out.println("<body>");

            // Contenedor principal para mantener coherencia visual
            out.println("<div class='main-container'>");

            // Título de la página de productos
            out.println("<h1 class='page-title'>Listado de Productos</h1>");

            // Saludo al usuario autenticado, bien posicionado
            usernameOptional.ifPresent(username ->
                    out.println("<div class='user-greeting'>Hola " + username + "</div>")
            );

            // Tabla de productos
            out.println("<table>");
            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>Nombre</th>");
            out.println("<th>Tipo</th>");

            if (usernameOptional.isPresent()) {
                out.println("<th>Precio</th>");
                out.println("<th>Stock</th>");
                out.println("<th>Descripción</th>");
                out.println("<th>Fecha caducidad</th>");
                out.println("<th>Fecha elaboración</th>");
                out.println("<th>Opciones</th>");
            }
            out.println("</tr>");

            for (Producto p : productos) {
                out.println("<tr>");
                out.println("<td>" + p.getIdProducto() + "</td>");
                out.println("<td>" + p.getNombre() + "</td>");
                out.println("<td>" + p.getTipo() + "</td>");

                if (usernameOptional.isPresent()) {
                    out.println("<td>" + p.getPrecio() + "</td>");
                    out.println("<td>" + p.getStock() + "</td>");
                    out.println("<td>" + p.getDescripcion() + "</td>");
                    out.println("<td>" + p.getFechaCaducidad() + "</td>");
                    out.println("<td>" + p.getFechaElaboracion() + "</td>");
                    out.println("<td><a href='"
                            + req.getContextPath()
                            + "/agregar-carro?id="
                            + p.getIdProducto()
                            + "' class='nav-button'>Agregar al carro</a></td>");
                }
                out.println("</tr>");
            }

            out.println("</table>");

            // Botones de navegación al final de la página de productos
            out.println("<div class='nav-buttons'>");
            out.println("  <a href='" + req.getContextPath() + "/index.html' class='nav-button secondary'>Volver al inicio</a>");
            out.println("  <a href='" + req.getContextPath() + "/ver-carro' class='nav-button'>Ver carrito</a>");
            out.println("</div>");

            out.println("</div>");

            out.println("</body>");
            out.println("</html>");
        }
    }
}
