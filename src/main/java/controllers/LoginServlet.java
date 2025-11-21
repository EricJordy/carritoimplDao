package controllers;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.0
 * Descripción: Servlet encargado de gestionar el inicio de sesión de usuarios.
 * Valida las credenciales, crea la sesión, incrementa un contador de logins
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
import java.io.PrintWriter;
import java.util.Optional;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    // Credenciales de acceso válidas para el usuario (simples para pruebas)
    final static String USERNAME = "admin";
    final static String PASSWORD = "12345";

    // Contador de inicios de sesión a nivel de Servlet
    private int loginCounter = 0;

    // Servicio de autenticación basado en sesiones HTTP
    private LoginServiceSessionImpl authService = new LoginServiceSessionImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // Se utiliza el servicio para obtener el usuario autenticado desde la sesión
        LoginService auth = new LoginServiceSessionImpl();
        Optional<String> usernameOptional = authService.getUsername(req);

        // Si el usuario ya está autenticado, se muestra un mensaje de bienvenida
        if (usernameOptional.isPresent()) {
            resp.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = resp.getWriter()) {
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<meta charset=utf-8>");
                out.println("<title>Hola " + usernameOptional.get() + "</title>");
                // Se enlaza la hoja de estilos principal
                out.println("<link rel='stylesheet' href='" + req.getContextPath() + "/css/styles.css'>");
                out.println("</head>");
                out.println("<body>");
                out.println("<h1>Hola " + usernameOptional.get() + " has iniciado sesión con éxito!</h1>");
                out.println("<p><a href='" + req.getContextPath() + "/index.html'>volver</a></p>");
                out.println("<p><a href='" + req.getContextPath() + "/logout'>cerrar sesión</a></p>");
                out.println("</body>");
                out.println("</html>");
            }
        } else {
            // Si no está autenticado, se redirige al formulario de login (JSP)
            getServletContext().getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // Se capturan las credenciales enviadas desde el formulario
        String username = req.getParameter("user");
        String password = req.getParameter("password");

        // Se validan las credenciales contra las constantes definidas
        if (USERNAME.equals(username) && PASSWORD.equals(password)) {

            // Si son correctas, se crea (o recupera) la sesión y se guarda el nombre de usuario
            HttpSession session = req.getSession();
            session.setAttribute("username", username);

            // Se incrementa el contador interno de inicios de sesión
            loginCounter++;

            // Se guarda el contador en el contexto de la aplicación
            // para que sea accesible desde otros servlets (como IndexServlet)
            getServletContext().setAttribute("loginCounter", loginCounter);

            // Después de iniciar sesión se redirige al listado de productos
            resp.sendRedirect(req.getContextPath() + "/productos");
        } else {
            // Si las credenciales no son válidas, se responde con un error 401 (no autorizado)
            resp.sendError(HttpServletResponse.SC_UNAUTHORIZED,
                    "Lo sentimos no esta autorizado para ingresar a esta página!");
        }
    }

    // Método auxiliar estático para obtener el contador desde el contexto de la aplicación
    public static int getLoginCounter(HttpServletRequest req) {
        Integer counter = (Integer) req.getServletContext().getAttribute("loginCounter");
        return counter != null ? counter : 0;
    }
}
