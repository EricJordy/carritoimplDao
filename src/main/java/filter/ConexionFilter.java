package filter;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.0
 * Descripción: Filtro que gestiona la conexión a la base de datos
 */

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletResponse;
import util.ConexionBDD;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

// Implementamos una anotación. Esta anotación
// permite aplicar el filtro a todas las rutas de la aplicación
@WebFilter("/*")
public class ConexionFilter implements Filter {
    /*
     * Una clase Filter en Java es un objeto que realiza tareas
     * de filtrado en las solicitudes cliente-servidor y en las
     * respuestas hacia un recurso. Los filtros se pueden ejecutar
     * en servidores compatibles con Jakarta EE.
     *
     * Los filtros interceptan solicitudes y respuestas de manera
     * dinámica para transformar o utilizar la información que contienen.
     * El filtrado se realiza mediante el método doFilter.
     */

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain filterChain)
            throws IOException, ServletException {
        /*
         * request: petición que hace el cliente.
         * response: respuesta que enviará el servidor al cliente.
         * filterChain: representa la cadena de filtros. El método
         * chain.doFilter(request, response) pasa el control al siguiente
         * filtro o al recurso destino (Servlet/JSP).
         */

        // Obtenemos una conexión a la base de datos desde la clase de utilidad
        try (Connection conn = ConexionBDD.getConnection()) {

            // Verificamos el modo de auto-commit de la conexión
            // Si está en true, lo desactivamos para controlar transacciones manualmente
            if (conn.getAutoCommit()) {
                conn.setAutoCommit(false);
            }

            try {
                // Agregamos la conexión como atributo en la solicitud
                // para que otros componentes (servlets, DAOs) puedan usarla
                request.setAttribute("conn", conn);

                // Pasamos la solicitud y la respuesta al siguiente filtro o recurso destino
                filterChain.doFilter(request, response);

                // Si todo fue bien, confirmamos la transacción
                conn.commit();
            } catch (SQLException e) {
                // En caso de error en la ejecución, se hace rollback de la transacción
                conn.rollback();

                // Enviamos un código HTTP 500 al cliente indicando error interno del servidor
                ((HttpServletResponse) response).sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, e.getMessage());
                e.printStackTrace();
            }
        } catch (SQLException throwables) {
            // Si hay problemas para obtener la conexión, se registra el error
            throwables.printStackTrace();
        }
    }
}
