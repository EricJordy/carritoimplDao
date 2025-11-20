package controllers;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.0
 * Descripción: Servlet que permite agregar productos al carrito de compras.
 * Obtiene el producto por su ID, gestiona la sesión y actualiza el detalle del carrito
 */

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import models.DetalleCarro;
import models.ItemCarro;
import models.Producto;
import services.ProductoServices;
import services.ProductosServicesImpl;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/agregar-carro")
public class AgregarCarroServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // Se obtiene el parámetro "id" del producto desde la URL y se convierte a tipo Long
        Long id = Long.parseLong(req.getParameter("id"));

        // Se instancia el servicio de productos (lista simulada en memoria)
        ProductoServices service = new ProductosServicesImpl();

        // Se busca el producto por su ID usando Optional para manejar nulos
        Optional<Producto> producto = service.porId(id);

        // Si el producto existe, se procede a agregarlo al carrito
        if (producto.isPresent()) {

            // Se crea un nuevo ítem de carrito con cantidad inicial 1
            ItemCarro item = new ItemCarro(1, producto.get());

            // Se obtiene (o crea) la sesión HTTP del usuario
            HttpSession session = req.getSession();

            // Objeto que representa el detalle completo del carrito
            DetalleCarro detalleCarro;

            // Si aún no existe un carrito en la sesión, se crea uno nuevo
            if (session.getAttribute("carro") == null) {
                detalleCarro = new DetalleCarro();
                session.setAttribute("carro", detalleCarro);
            } else {
                // Si ya existe, se recupera el carrito guardado en la sesión
                detalleCarro = (DetalleCarro) session.getAttribute("carro");
            }

            // Se agrega el ítem al carrito (si existe se incrementa la cantidad)
            detalleCarro.addItemCarro(item);
        }

        // Después de agregar, se redirige al usuario a la vista del carrito
        resp.sendRedirect(req.getContextPath() + "/ver-carro");
    }
}
