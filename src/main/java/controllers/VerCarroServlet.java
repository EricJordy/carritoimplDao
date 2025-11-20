package controllers;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.0
 * Descripción: Servlet que redirige a la vista del carrito de compras.
 * Encapsula el reenvío hacia el JSP carro.jsp para mostrar los productos añadidos al carrito.
 */

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/ver-carro")
public class VerCarroServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        // Reenvía la petición al JSP carro.jsp para mostrar el detalle del carrito
        getServletContext().getRequestDispatcher("/carro.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        // En este caso, se maneja POST de la misma forma que GET, reenviando al mismo JSP
        getServletContext().getRequestDispatcher("/carro.jsp").forward(request, response);
    }
}
