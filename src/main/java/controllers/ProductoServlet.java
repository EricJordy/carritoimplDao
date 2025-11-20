package controllers;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.0
 * Descripción: Servlet encargado de mostrar el listado de productos.
 * Consulta los productos desde el servicio y genera una tabla HTML.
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

        // Instancia del servicio de productos (datos simulados en memoria)
        ProductoServices service = new ProductosServicesImpl();
        List<Producto> productos = service.listar();

        // Servicio de login para obtener el usuario autenticado (si existe)
        LoginService auth = new LoginServiceSessionImpl();
        Optional<String> usernameOptional = auth.getUsername(req);

        // Configuramos la respuesta como HTML con codificación UTF-8
        resp.setContentType("text/html;charset=UTF-8");

        // Construcción manual del HTML usando PrintWriter
        try (PrintWriter out = resp.getWriter()) {

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='utf-8'>");
            out.println("<title>Listado de Productos</title>");
            // Vinculación de la hoja de estilos principal
            out.println("<link rel='stylesheet' href='" + req.getContextPath() + "/css/styles.css'>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Listado de Productos</h1>");

            // Si el usuario está autenticado, se muestra un saludo personalizado
            usernameOptional.ifPresent(username ->
                    out.println("<div class='user-greeting'>Hola " + username + "</div>")
            );

            // Generación de la tabla HTML de productos
            out.println("<table>");
            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>Nombre</th>");
            out.println("<th>Tipo</th>");

            // Si hay usuario autenticado, se muestran columnas adicionales
            if (usernameOptional.isPresent()) {
                out.println("<th>Precio</th>");
                out.println("<th>Stock</th>");
                out.println("<th>Descripción</th>");
                out.println("<th>Fecha caducidad</th>");
                out.println("<th>Fecha elaboración</th>");
                out.println("<th>Opciones</th>");
            }
            out.println("</tr>");

            // Se recorre la lista de productos y se generan las filas de la tabla
            for (Producto p : productos) {
                out.println("<tr>");
                out.println("<td>" + p.getIdProducto() + "</td>");
                out.println("<td>" + p.getNombre() + "</td>");
                out.println("<td>" + p.getTipo() + "</td>");

                // Detalle completo solo para usuarios logueados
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
            out.println("</body>");
            out.println("</html>");
        }
    }
}
